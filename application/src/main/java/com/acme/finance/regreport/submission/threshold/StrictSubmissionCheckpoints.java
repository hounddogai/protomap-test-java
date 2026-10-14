package com.acme.finance.regreport.submission.threshold;

public final class StrictSubmissionCheckpoints {
    private StrictSubmissionCheckpoints() {}

    /** Starts a strict submission checkpoint in status created. */
    public static StrictSubmissionCheckpoint newStrictSubmissionCheckpoint(String code, String title) {
        return new StrictSubmissionCheckpoint(code, title, 0.0, 0.0, 0, StrictSubmissionCheckpointStatus.CREATED);
    }
}
