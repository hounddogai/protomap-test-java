package com.acme.finance.regreport.submission.tier;

public final class SubmissionRollups {
    private SubmissionRollups() {}

    /** Starts a submission rollup in status created. */
    public static SubmissionRollup newSubmissionRollup(String code, String title) {
        return new SubmissionRollup(code, title, 0.0, 0.0, "", 0, "", 0.0, "", "", SubmissionRollupStatus.CREATED);
    }
}
