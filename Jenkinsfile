pipeline {
    agent none

    stages {
        stage('Build') {
            agent {
                docker {
                    image 'maven:3.9-eclipse-temurin-21'
                }
            }
            steps {
                sh 'echo "=== Container de Build (ID): $(hostname) ==="'
                sh 'mvn -Duser.home=/tmp clean test-compile'
                stash name: 'build-target', includes: 'target/**'
            }
        }

        stage('Test') {
            agent {
                docker {
                    image 'maven:3.9-eclipse-temurin-21'
                }
            }
            steps {
                sh 'echo "=== Container de Teste (ID): $(hostname) ==="'
                unstash 'build-target'
                sh 'mvn -Duser.home=/tmp test'
            }
            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }
    }
}