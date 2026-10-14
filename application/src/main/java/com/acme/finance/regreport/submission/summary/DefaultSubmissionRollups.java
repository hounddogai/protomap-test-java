package com.acme.finance.regreport.submission.summary;

public final class DefaultSubmissionRollups {
    private DefaultSubmissionRollups() {}

    /** Starts a default submission rollup in status idle. */
    public static DefaultSubmissionRollup newDefaultSubmissionRollup(String code, String label) {
        return new DefaultSubmissionRollup(code, label, "", 0, 0.0, 0.0, 0, 0.0, DefaultSubmissionRollupStatus.IDLE);
    }
}
