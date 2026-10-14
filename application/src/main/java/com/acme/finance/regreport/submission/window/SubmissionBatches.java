package com.acme.finance.regreport.submission.window;

public final class SubmissionBatches {
    private SubmissionBatches() {}

    /** Starts a submission batch in status created. */
    public static SubmissionBatch newSubmissionBatch(String code, String title) {
        return new SubmissionBatch(code, title, "", 0, 0, "", "", 0.0, 0.0, SubmissionBatchStatus.CREATED);
    }
}
