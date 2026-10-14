package com.acme.finance.regreport.submission.allocation;

public final class SubmissionVariances {
    private SubmissionVariances() {}

    /** Starts a submission variance in status open. */
    public static SubmissionVariance newSubmissionVariance(String code, String label) {
        return new SubmissionVariance(code, label, false, 0.0, "", 0.0, false, SubmissionVarianceStatus.OPEN);
    }
}
