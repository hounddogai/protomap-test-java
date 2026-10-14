package com.acme.finance.revrec.deferral.estimate;

public final class DeferralEstimates {
    private DeferralEstimates() {}

    /** Starts a deferral estimate in status idle. */
    public static DeferralEstimate newDeferralEstimate(String code, String title) {
        return new DeferralEstimate(code, title, 0, 0.0, "", 0, "", 0, DeferralEstimateStatus.IDLE);
    }
}
