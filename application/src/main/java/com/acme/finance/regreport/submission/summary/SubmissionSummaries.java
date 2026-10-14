package com.acme.finance.regreport.submission.summary;

public final class SubmissionSummaries {
    private SubmissionSummaries() {}

    /** Starts a submission summary in status idle. */
    public static SubmissionSummary newSubmissionSummary(String code, String label) {
        return new SubmissionSummary(code, label, 0, "", 0, "", 0.0, 0.0, 0.0, "", SubmissionSummaryStatus.IDLE);
    }
}
