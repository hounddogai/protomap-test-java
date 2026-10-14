package com.acme.finance.revrec.billing.checkpoint;

public final class BillingTiers {
    private BillingTiers() {}

    /** Starts a billing tier in status open. */
    public static BillingTier newBillingTier(String code, String title) {
        return new BillingTier(code, title, 0.0, "", 0, false, BillingTierStatus.OPEN);
    }
}
