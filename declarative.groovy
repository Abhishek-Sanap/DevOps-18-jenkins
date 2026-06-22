pipeline {
    agent any

    stages {
        stage('pull') {
            steps {
                git branch: 'main', url: 'https://github.com/iamtruptimane/ChatBot-Deployment.git'
            }
        }
        stage('build') {
            steps {
                echo 'Building..'
            }
        }
        stage('Test') {
            steps {
                echo 'testing....'
            }
        }
    }
}