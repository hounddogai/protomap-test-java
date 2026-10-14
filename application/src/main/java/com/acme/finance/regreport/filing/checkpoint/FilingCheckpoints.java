package com.acme.finance.regreport.filing.checkpoint;

public final class FilingCheckpoints {
    private FilingCheckpoints() {}

    /** Starts a filing checkpoint in status created. */
    public static FilingCheckpoint newFilingCheckpoint(String code, String name) {
        return new FilingCheckpoint(code, name, "", "", "", 0.0, 0, "", "", "", 0.0, FilingCheckpointStatus.CREATED);
    }
}
