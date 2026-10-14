package com.acme.finance.regreport.submission.summary;

public final class FallbackSubmissionOverrides {
    private FallbackSubmissionOverrides() {}

    /** Starts a fallback submission override in status requested. */
    public static FallbackSubmissionOverride newFallbackSubmissionOverride(String code, String name) {
        return new FallbackSubmissionOverride(
                code,
                name,
                "",
                "",
                "",
                "",
                0.0,
                "",
                FallbackSubmissionOverrideStatus.REQUESTED);
    }
}
