#!/usr/bin/env groovy

def call(String imageName) {
    echo "Deploying $imageName to EC2..."
    def dockerComposeCmd = "IMAGE=${imageName} docker compose -f docker-compose.yaml up --detach"
    withCredentials([string(credentialsId: 'ec2-instance-host', variable: 'EC2_HOST')]) {
        sshagent(credentials: ['ec2-instance-key']) {
            sh "scp -o StrictHostKeyChecking=no docker-compose.yaml ec2-user@\$EC2_HOST:/home/ec2-user"
            sh "ssh -o StrictHostKeyChecking=no ec2-user@\$EC2_HOST '${dockerComposeCmd}'"
        }
    }
}
