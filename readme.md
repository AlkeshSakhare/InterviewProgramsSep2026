Update Maven dependencies automatically
----------------------------------------

How to use it
You only need these commands:

Step 1 – Check available updates

    mvn versions:display-dependency-updates

Step 2 – Update all dependencies to latest stable releases

    mvn versions:use-latest-releases

Step 3 – Build and test

    mvn clean install

Step 4 – Verify updated dependencies

    mvn dependency:tree

Important distinction
---------------------

- versions:use-latest-releases updates your pom.xml.
- It does not automatically run every time you execute mvn clean install.
- You must execute the update command when you want to upgrade dependencies.