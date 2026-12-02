pipeline {
	agent any
	
	stages{
		stage('Checkout'){
			steps{
				Checkout scm
			}
		}
		stage('build'){
			steps{
				echo 'Comlling java Application'
				bat 'javac App.java Application'
			}
		}
		stage('test'){
			steps{
				echo 'Comlling java Application'
				bat 'javac .cp .AppTest'
				
			}
		}
		stage('run Application'){
			steps{
				echo 'Comlling java Application'
				bat 'javac .cp .App'
				
				
			}
		}
	}
post{
	success{
		echo 'CI pipeline completed successfully'
	}
	failure{
		echo'CI pipeline failed'
		
	}
}
	
		

	}


