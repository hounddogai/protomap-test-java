package com.acme.finance.revrec.billing.notice;

public final class PrimaryBillingTiers {
    private PrimaryBillingTiers() {}

    /** Starts a primary billing tier in status requested. */
    public static PrimaryBillingTier newPrimaryBillingTier(String code, String title) {
        return new PrimaryBillingTier(code, title, "", 0.0, "", 0, 0, 0, false, PrimaryBillingTierStatus.REQUESTED);
    }
}
