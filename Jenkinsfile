pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                sh 'chmod +x gradlew'
                sh './gradlew clean build'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t demo-app:jenkins .'
            }
        }

        stage('Check Image') {
            steps {
                sh 'docker images | grep demo-app'
            }
        }
    }
}
