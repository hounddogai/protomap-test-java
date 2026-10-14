package com.acme.finance.regreport.submission.budget;

public final class SubmissionTiers {
    private SubmissionTiers() {}

    /** Starts a submission tier in status open. */
    public static SubmissionTier newSubmissionTier(String code, String title) {
        return new SubmissionTier(code, title, 0.0, "", "", false, SubmissionTierStatus.OPEN);
    }
}
