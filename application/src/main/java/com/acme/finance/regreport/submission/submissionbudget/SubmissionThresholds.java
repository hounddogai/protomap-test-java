package com.acme.finance.regreport.submission.submissionbudget;

import java.util.HashMap;

public final class SubmissionThresholds {
    private SubmissionThresholds() {}

    /** Starts a submission threshold in status requested. */
    public static SubmissionThreshold newSubmissionThreshold(String code, String label) {
        return new SubmissionThreshold(
                code,
                label,
                new HashMap<>(),
                0.0,
                0,
                0,
                "",
                SubmissionThresholdStatus.REQUESTED);
    }
}
