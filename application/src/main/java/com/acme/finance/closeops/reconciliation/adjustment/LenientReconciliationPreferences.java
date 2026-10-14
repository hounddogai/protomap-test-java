package com.acme.finance.closeops.reconciliation.adjustment;

public final class LenientReconciliationPreferences {
    private LenientReconciliationPreferences() {}

    /** Starts a lenient reconciliation preference in status created. */
    public static LenientReconciliationPreference newLenientReconciliationPreference(String code, String name) {
        return new LenientReconciliationPreference(
                code,
                name,
                "",
                "",
                "",
                0,
                LenientReconciliationPreferenceStatus.CREATED);
    }
}
