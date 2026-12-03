pipeline {
    agent any

    tools {
        // Configure this exact name under Manage Jenkins > Tools.
        jdk 'java-jdk'
        maven 'maven3'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Compile') {
            steps {
                bat 'mvn -B clean compile'
            }
        }

        stage('JUnit Tests') {
            steps {
                // If a test fails, this command fails the stage/build.
                bat 'mvn -B test'
            }
        }
    }

    post {
        always {
            // Requires the Jenkins JUnit plugin.
            junit testResults: 'target/surefire-reports/*.xml',
                  allowEmptyResults: false
        }
        success {
            echo 'All JUnit tests passed.'
        }
        failure {
            echo 'Build or tests failed. Check the console and JUnit report.'
        }
    }
}
