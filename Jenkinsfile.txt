pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Compiling Java Program'
                bat 'if not exist build mkdir build'
                bat 'javac -d build app.java apptest.java'
            }
        }

        stage('Test') {
            steps {
                echo 'Executing automated test'
                bat 'java -cp build apptest'
            }
        }

        stage('Run Application') {
            steps {
                echo 'Running Java application'
                bat 'java -cp build app'
            }
        }
    }

    post {
        success {
            echo 'CI Pipeline completed successfully'
        }
        failure {
            echo 'CI Pipeline failed'
        }
    }
}
