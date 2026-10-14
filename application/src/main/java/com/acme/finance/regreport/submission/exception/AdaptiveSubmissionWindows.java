package com.acme.finance.regreport.submission.exception;

public final class AdaptiveSubmissionWindows {
    private AdaptiveSubmissionWindows() {}

    /** Starts a adaptive submission window in status draft. */
    public static AdaptiveSubmissionWindow newAdaptiveSubmissionWindow(String code, String name) {
        return new AdaptiveSubmissionWindow(
                code,
                name,
                "",
                0.0,
                0.0,
                "",
                "",
                0,
                0.0,
                0.0,
                false,
                AdaptiveSubmissionWindowStatus.DRAFT);
    }
}
