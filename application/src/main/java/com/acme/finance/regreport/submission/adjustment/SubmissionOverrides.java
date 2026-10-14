package com.acme.finance.regreport.submission.adjustment;

public final class SubmissionOverrides {
    private SubmissionOverrides() {}

    /** Starts a submission override in status draft. */
    public static SubmissionOverride newSubmissionOverride(String code, String label) {
        return new SubmissionOverride(code, label, 0.0, 0, "", SubmissionOverrideStatus.DRAFT);
    }
}
