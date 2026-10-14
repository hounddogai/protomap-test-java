package com.acme.finance.revrec.billing.target;

public final class BillingTargets {
    private BillingTargets() {}

    /** Starts a billing target in status created. */
    public static BillingTarget newBillingTarget(String code, String label) {
        return new BillingTarget(code, label, 0, "", "", 0.0, "", false, 0.0, BillingTargetStatus.CREATED);
    }
}
