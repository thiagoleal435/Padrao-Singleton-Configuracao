public final class JogoConfig {
    // Campos imutaveis para que todas as chamadas compartilhem os mesmos dados carregados.
    private final long appId;
    private final String userName;
    private final String language;
    private final boolean offline;
    private final boolean autoDlc;
    private final long buildId;
    private final String dlcName;
    private final boolean updateDb;
    private final String signature;
    private final String windowInfo;
    private final String lvWindowInfo;
    private final String applicationPath;
    private final String workingDirectory;
    private final boolean waitForExit;
    private final boolean noOperation;

    public JogoConfig(long appId, String userName, String language, boolean offline,
                      boolean autoDlc, long buildId, String dlcName, boolean updateDb,
                      String signature, String windowInfo, String lvWindowInfo,
                      String applicationPath, String workingDirectory, boolean waitForExit,
                      boolean noOperation) {
        this.appId = appId;
        this.userName = userName;
        this.language = language;
        this.offline = offline;
        this.autoDlc = autoDlc;
        this.buildId = buildId;
        this.dlcName = dlcName;
        this.updateDb = updateDb;
        this.signature = signature;
        this.windowInfo = windowInfo;
        this.lvWindowInfo = lvWindowInfo;
        this.applicationPath = applicationPath;
        this.workingDirectory = workingDirectory;
        this.waitForExit = waitForExit;
        this.noOperation = noOperation;
    }

    public long getAppId() { return appId; }
    public String getUserName() { return userName; }
    public String getLanguage() { return language; }
    public boolean isOffline() { return offline; }
    public boolean isAutoDlc() { return autoDlc; }
    public long getBuildId() { return buildId; }
    public String getDlcName() { return dlcName; }
    public boolean isUpdateDb() { return updateDb; }
    public String getSignature() { return signature; }
    public String getWindowInfo() { return windowInfo; }
    public String getLvWindowInfo() { return lvWindowInfo; }
    public String getApplicationPath() { return applicationPath; }
    public String getWorkingDirectory() { return workingDirectory; }
    public boolean isWaitForExit() { return waitForExit; }
    public boolean isNoOperation() { return noOperation; }

    @Override
    public String toString() {
        // Mantem a representacao impressa no mesmo formato chave=valor do arquivo.
        return "AppId=" + appId + '\n'
                + "UserName=" + userName + '\n'
                + "Language=" + language + '\n'
                + "Offline=" + asConfigValue(offline) + '\n'
                + "AutoDLC=" + asConfigValue(autoDlc) + '\n'
                + "BuildId=" + buildId + '\n'
                + "DLCName=" + dlcName + '\n'
                + "UpdateDB=" + asConfigValue(updateDb) + '\n'
                + "Signature=" + signature + '\n'
                + "WindowInfo=" + windowInfo + '\n'
                + "LVWindowInfo=" + lvWindowInfo + '\n'
                + "ApplicationPath=" + applicationPath + '\n'
                + "WorkingDirectory=" + workingDirectory + '\n'
                + "WaitForExit=" + asConfigValue(waitForExit) + '\n'
                + "NoOperation=" + asConfigValue(noOperation);
    }

    private static int asConfigValue(boolean value) {
        // O arquivo usa 0 e 1 em vez dos literais true e false.
        return value ? 1 : 0;
    }
}
