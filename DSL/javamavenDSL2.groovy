job('Java Maven App DSL') {
    description('Java Maven App con DSL para el curso de Jenkins')
  	customWorkspace('/var/jenkins_home/workspace/Java Maven App DSL')
    scm {
        /**git('https://github.com/angel8610/test_maven_jenkins.git', 'main') { node ->
            node / gitConfigName('angel8610')
            node / gitConfigEmail('donatoangel.bautista@gmail.com')
        }*/
        git {
            remote {
                url('https://github.com/angel8610/test_maven_jenkins.git')
            }
            branch('*/main')
            extensions {
                userIdentity {
                    name('angel8610')
                    email('donatoangel.bautista@gmail.com')
                }
            }
        }
    }
    steps {
        maven {
          mavenInstallation('mavenjenkins')
          goals('-B -DskipTests clean package')
        }
        maven {
          mavenInstallation('mavenjenkins')
          goals('test')
        }
        /**shell('''
          echo "Entrega: Desplegando la aplicación" 
          java -jar "$WORKSPACE/target/my-app-1.0-SNAPSHOT.jar"
        ''')*/
      	shell('''
          echo "Entrega: Desplegando la aplicación" 
          java -jar "/var/jenkins_home/workspace/Java Maven App DSL/target/my-app-1.0-SNAPSHOT.jar"
        ''')
    }
    publishers {
        archiveArtifacts('target/*.jar')
        archiveJunit('target/surefire-reports/*.xml')
		mailer('donatoangel.bautista@gmail.com', true, true)
		/**slackNotifier {
            notifyAborted(true)
            notifyEveryFailure(true)
            notifyNotBuilt(false)
            notifyUnstable(false)
            notifyBackToNormal(true)
            notifySuccess(true)
            notifyRepeatedFailure(false)
            startNotification(false)
            includeTestSummary(false)
            includeCustomMessage(false)
            customMessage(null)
            sendAs(null)
            commitInfoChoice('NONE')
            teamDomain(null)
            authToken(null)
       }*/
    }
}
