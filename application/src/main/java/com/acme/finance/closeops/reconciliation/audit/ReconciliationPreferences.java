package com.acme.finance.closeops.reconciliation.audit;

public final class ReconciliationPreferences {
    private ReconciliationPreferences() {}

    /** Starts a reconciliation preference in status new. */
    public static ReconciliationPreference newReconciliationPreference(String code, String name) {
        return new ReconciliationPreference(code, name, "", 0, "", 0.0, "", 0.0, 0, ReconciliationPreferenceStatus.NEW);
    }
}
