package com.acme.finance.revrec.billing.window;

public final class BillingManifests {
    private BillingManifests() {}

    /** Starts a billing manifest in status created. */
    public static BillingManifest newBillingManifest(String code, String label) {
        return new BillingManifest(code, label, 0, "", "", 0, 0.0, "", 0.0, false, BillingManifestStatus.CREATED);
    }
}
