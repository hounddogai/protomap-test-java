package com.acme.finance.regreport.submission.submissionrequest;

public final class AdaptiveSubmissionThresholds {
    private AdaptiveSubmissionThresholds() {}

    /** Starts a adaptive submission threshold in status draft. */
    public static AdaptiveSubmissionThreshold newAdaptiveSubmissionThreshold(String code, String name) {
        return new AdaptiveSubmissionThreshold(code, name, 0.0, 0, "", 0, 0.0, AdaptiveSubmissionThresholdStatus.DRAFT);
    }
}
