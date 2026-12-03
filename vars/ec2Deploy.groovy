#!/usr/bin/env groovy

def call(String imageName) {
    echo "Deploying $imageName to EC2..."
    def dockerCmd = "docker run -d -p 8080:8080 ${imageName}"
    withCredentials([string(credentialsId: 'ec2-instance-host', variable: 'EC2_HOST')]) {
        sshagent(credentials: ['ec2-instance-key']) {
            sh "ssh -o StrictHostKeyChecking=no ec2-user@\$EC2_HOST ${dockerCmd}"
        }
    }
}
