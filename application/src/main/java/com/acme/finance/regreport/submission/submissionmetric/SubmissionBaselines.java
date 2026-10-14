package com.acme.finance.regreport.submission.submissionmetric;

import java.util.HashMap;

public final class SubmissionBaselines {
    private SubmissionBaselines() {}

    /** Starts a submission baseline in status new. */
    public static SubmissionBaseline newSubmissionBaseline(String code, String label) {
        return new SubmissionBaseline(code, label, 0, "", new HashMap<>(), "", 0.0, SubmissionBaselineStatus.NEW);
    }
}
