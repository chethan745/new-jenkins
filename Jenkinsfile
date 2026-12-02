pipeline {
    agent any
    stages {
        stage('checkout') {
            steps {
                checkout scm
            }
        }
        stage('build') {
            steps {
                echo 'compiling java code'
                bat 'javac App.java AppTest.java'
            }
        }
        stage('test') {
            steps {
                echo 'executing automated tests'
                bat 'java -cp . AppTest'
            }
        }
        stage('run application') {
            steps {
                echo 'running java application'
                bat 'java -cp . App'
            }
        }
    }
    post {
        success {
            echo 'CI pipeline completed successfully'
        }
        failure {
            echo 'CI pipeline failed'
        }
    }
}
