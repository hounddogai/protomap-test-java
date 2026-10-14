package com.acme.finance.regreport.submission.threshold;

public final class PendingSubmissionOverrides {
    private PendingSubmissionOverrides() {}

    /** Starts a pending submission override in status open. */
    public static PendingSubmissionOverride newPendingSubmissionOverride(String code, String title) {
        return new PendingSubmissionOverride(code, title, 0.0, 0, 0.0, "", PendingSubmissionOverrideStatus.OPEN);
    }
}
