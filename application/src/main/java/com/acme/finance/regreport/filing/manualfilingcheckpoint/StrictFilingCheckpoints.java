package com.acme.finance.regreport.filing.manualfilingcheckpoint;

public final class StrictFilingCheckpoints {
    private StrictFilingCheckpoints() {}

    /** Starts a strict filing checkpoint in status proposed. */
    public static StrictFilingCheckpoint newStrictFilingCheckpoint(String code, String name) {
        return new StrictFilingCheckpoint(
                code,
                name,
                "",
                0.0,
                0,
                "",
                "",
                0,
                0,
                "",
                StrictFilingCheckpointStatus.PROPOSED);
    }
}
