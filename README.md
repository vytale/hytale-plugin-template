# HytalePlugin Template

This project is meant to be a starting point that can 'do-it-all' for HyTale plugins. Whenever I want to start a new plugin, I will clone this project and start from it. It was made for **Windows** and **IntelliJ**, but should work on other operating systems with little to no work-arounds. The project is generated through Gradle (Groovy). There are gradle tasks configured to automaticly update/download everything needed to develop your plugin and host your development server. You may also use IntelliJ to debug your plugin.

## Fully customizable
Everything is configurable through the `build.gradle` file. From the location where you downloader the server Assets.zip, the server.jar and even where you run said server.
For simple configuration, just change the `hytaleDevDir` variable to where you want everything else to be.
Otherwise, there are variables for just about everything the tasks will generate.

## Instructions
1. Clone the repository
2. (Optional) Configure variables in `build.gradle`
3. Load gradle project *(sidebar elephant, reload-all button)*
4. Run the *magic* `updateAll` task. It will:
    - Download the `hytale-downloader` from HyTale's website
    - Run the `hytale-downloder` and install server files
        - You will be asked to authenticate. Click the link in the build console to authenticate your hytale-downloader. You will need to do this only the first time.
5. You may then run the `runServer`.
    - You will be asked to authenticate. You may use `/auth login web browser` to receive a link allowing to authenticate through your web browser.
    - If you want to skip this step in the future, you may use `/auth persistence Encrypted` to "*save*" your login info locally *(no real danger unless you share your server files)*
    - After authentication, server will boot with your plugin integrated.
    - Use **debug** with `runServer` task to debug your plugin while your server is running.
        - When hitting a debug point, server will pause, most likely disconnecting connected players. You may reconnect after resuming the execution.

This project is meant as a general utility. If you think there's something missing, feel free to Merge Request or just Fork it with your changes. Hopefully we can make it even easier to mod in Hytale!