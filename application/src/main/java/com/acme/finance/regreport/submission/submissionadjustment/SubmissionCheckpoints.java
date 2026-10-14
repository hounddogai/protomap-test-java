package com.acme.finance.regreport.submission.submissionadjustment;

public final class SubmissionCheckpoints {
    private SubmissionCheckpoints() {}

    /** Starts a submission checkpoint in status open. */
    public static SubmissionCheckpoint newSubmissionCheckpoint(String code, String title) {
        return new SubmissionCheckpoint(
                code,
                title,
                "",
                0.0,
                "",
                0,
                "",
                0.0,
                "",
                false,
                SubmissionCheckpointStatus.OPEN);
    }
}
