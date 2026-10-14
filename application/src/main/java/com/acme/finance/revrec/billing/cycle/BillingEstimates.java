package com.acme.finance.revrec.billing.cycle;

public final class BillingEstimates {
    private BillingEstimates() {}

    /** Starts a billing estimate in status idle. */
    public static BillingEstimate newBillingEstimate(String code, String title) {
        return new BillingEstimate(code, title, 0, "", "", 0.0, 0, BillingEstimateStatus.IDLE);
    }
}
