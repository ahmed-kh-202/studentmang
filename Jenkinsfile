pipeline {
    agent any
    tools {
        jdk 'JAVA_HOME'
        maven 'M2_HOME'
    }
    environment {
        IMAGE_NAME = 'studentmang-app'
        DOCKERHUB_USER = 'ahmedkhadher'
        DOCKERHUB_CREDENTIALS_ID = 'dockerhub'
    }
    stages {
        stage('GIT') {
            steps {
                git branch: 'main', url: 'https://github.com/ahmed-kh-202/studentmang.git'
            }
        }
        stage('Build') {
            steps { sh 'mvn -B clean compile' }
        }
        stage('Tests') {
            steps { sh 'mvn -B test' }
        }
        stage('SonarQube') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    sh 'mvn -B org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.projectKey=studentmang-app'
                }
            }
        }
        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }
        stage('Package') {
            steps { sh 'mvn -B package -DskipTests' }
        }
        stage('Docker Image') {
            steps {
               sh 'docker build -t ${DOCKERHUB_USER}/${IMAGE_NAME}:${BUILD_NUMBER} -t ${DOCKERHUB_USER}/${IMAGE_NAME}:latest -t ${IMAGE_NAME} .'
            }
        }
        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(credentialsId: "${DOCKERHUB_CREDENTIALS_ID}", usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
                    sh 'echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin'
                    sh 'docker push ${DOCKERHUB_USER}/${IMAGE_NAME}:${BUILD_NUMBER}'
                    sh 'docker push ${DOCKERHUB_USER}/${IMAGE_NAME}:latest'
                }
            }
        }
    }
    post {
        always { sh 'docker logout || true' }
    }
}
