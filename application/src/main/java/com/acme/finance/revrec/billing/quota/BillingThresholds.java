package com.acme.finance.revrec.billing.quota;

public final class BillingThresholds {
    private BillingThresholds() {}

    /** Starts a billing threshold in status new. */
    public static BillingThreshold newBillingThreshold(String code, String name) {
        return new BillingThreshold(code, name, 0.0, 0.0, 0.0, BillingThresholdStatus.NEW);
    }
}
