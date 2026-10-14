package com.acme.finance.revrec.billing.allocation;

public final class BillingProfiles {
    private BillingProfiles() {}

    /** Starts a billing profile in status open. */
    public static BillingProfile newBillingProfile(String code, String label) {
        return new BillingProfile(code, label, "", 0.0, false, 0, 0, BillingProfileStatus.OPEN);
    }
}
