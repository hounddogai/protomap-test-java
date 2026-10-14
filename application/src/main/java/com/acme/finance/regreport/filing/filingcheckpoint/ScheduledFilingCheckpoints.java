package com.acme.finance.regreport.filing.filingcheckpoint;

import java.util.HashMap;

public final class ScheduledFilingCheckpoints {
    private ScheduledFilingCheckpoints() {}

    /** Starts a scheduled filing checkpoint in status open. */
    public static ScheduledFilingCheckpoint newScheduledFilingCheckpoint(String code, String name) {
        return new ScheduledFilingCheckpoint(
                code,
                name,
                "",
                "",
                0.0,
                0.0,
                0,
                new HashMap<>(),
                "",
                0.0,
                0,
                ScheduledFilingCheckpointStatus.OPEN);
    }
}
