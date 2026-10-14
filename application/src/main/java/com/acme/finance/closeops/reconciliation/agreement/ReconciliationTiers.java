package com.acme.finance.closeops.reconciliation.agreement;

public final class ReconciliationTiers {
    private ReconciliationTiers() {}

    /** Starts a reconciliation tier in status proposed. */
    public static ReconciliationTier newReconciliationTier(String code, String name) {
        return new ReconciliationTier(code, name, 0.0, "", 0.0, 0, ReconciliationTierStatus.PROPOSED);
    }
}
