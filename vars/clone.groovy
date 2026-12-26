def call(string url, string branch){
    echo "This is cloning function"
    git url: "${url}", branch: "${branch}"
    echo "Cloning is done"
}