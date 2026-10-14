package com.acme.finance.closeops.reconciliation.reconciliationcycle;

public final class ReconciliationProfiles {
    private ReconciliationProfiles() {}

    /** Starts a reconciliation profile in status draft. */
    public static ReconciliationProfile newReconciliationProfile(String code, String label) {
        return new ReconciliationProfile(code, label, "", 0.0, 0, "", ReconciliationProfileStatus.DRAFT);
    }
}
