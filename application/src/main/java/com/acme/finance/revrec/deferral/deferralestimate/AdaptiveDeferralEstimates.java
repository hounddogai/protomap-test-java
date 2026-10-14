package com.acme.finance.revrec.deferral.deferralestimate;

public final class AdaptiveDeferralEstimates {
    private AdaptiveDeferralEstimates() {}

    /** Starts a adaptive deferral estimate in status idle. */
    public static AdaptiveDeferralEstimate newAdaptiveDeferralEstimate(String code, String title) {
        return new AdaptiveDeferralEstimate(code, title, 0, "", "", AdaptiveDeferralEstimateStatus.IDLE);
    }
}
