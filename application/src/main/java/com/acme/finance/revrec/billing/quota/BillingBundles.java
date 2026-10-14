package com.acme.finance.revrec.billing.quota;

public final class BillingBundles {
    private BillingBundles() {}

    /** Starts a billing bundle in status draft. */
    public static BillingBundle newBillingBundle(String code, String label) {
        return new BillingBundle(code, label, 0.0, "", 0.0, BillingBundleStatus.DRAFT);
    }
}
