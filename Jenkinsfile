
pipeline {
    agent any

    options {
        // Conserva solo las últimas 10 ejecuciones
        buildDiscarder(logRotator(numToKeepStr: '10'))

        // Cancela la ejecución si supera los 15 minutos
        timeout(time: 15, unit: 'MINUTES')

        // Muestra la hora en cada línea del log
        timestamps()
    }

    stages {

        stage('1. Verificar Entorno') {
            steps {
                echo 'Comprobando Java y Maven en Windows...'

                bat '''
                    java -version
                    mvn --version
                '''
            }
        }

        stage('2. Compilar') {
            steps {
                echo 'Compilando el proyecto...'
                bat 'mvn clean compile -B'
            }
        }

        stage('3. Tests Unitarios') {
            steps {
                echo 'Ejecutando tests...'
                bat 'mvn test -B'
            }

            post {
                always {
                    // Registra los resultados de JUnit
                    junit allowEmptyResults: true,
                          testResults: '**/target/surefire-reports/*.xml'
                }
            }
        }

        stage('4. Empaquetar (JAR)') {
            steps {
                echo 'Generando el paquete JAR...'
                bat 'mvn package -DskipTests -B'
            }

            post {
                success {
                    // Guarda el JAR generado en Jenkins
                    archiveArtifacts artifacts: 'target/*.jar',
                                     fingerprint: true,
                                     allowEmptyArchive: true
                }
            }
        }
    }

    post {
        success {
            echo 'Pipeline completado con éxito.'
        }

        failure {
            echo 'El pipeline falló. Revisa la fase en rojo.'
        }

        always {
            // Limpia el workspace al terminar
            deleteDir()
        }
    }
}
