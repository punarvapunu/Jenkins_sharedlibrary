
def call(Map config) {
   echo "URL: ${config.url}"
   echo "BRANCH: ${config.branch}"
    if (config.branch == "master") {
        checkout([
            $class: 'GitSCM',
            branches: [[name: config.branch]],
            userRemoteConfigs: [[
                    url: config.url,
                    credentialsId: config.credentialsId
            ]]
        ])
    } else {
        error "Branch '${config.branch}' is not allowed. Only 'main' branch can be checked out."
    }
}


// {
//     url: 'https://github.com/itdefined-org-apps/maven_calculator_app.git',
//     branch: 'main',
//     credentialsId: 'my_github'
// }
