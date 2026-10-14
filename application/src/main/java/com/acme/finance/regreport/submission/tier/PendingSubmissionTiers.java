package com.acme.finance.regreport.submission.tier;

public final class PendingSubmissionTiers {
    private PendingSubmissionTiers() {}

    /** Starts a pending submission tier in status idle. */
    public static PendingSubmissionTier newPendingSubmissionTier(String code, String title) {
        return new PendingSubmissionTier(code, title, false, "", 0, PendingSubmissionTierStatus.IDLE);
    }
}
