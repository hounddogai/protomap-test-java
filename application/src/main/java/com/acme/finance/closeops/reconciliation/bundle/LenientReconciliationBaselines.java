package com.acme.finance.closeops.reconciliation.bundle;

public final class LenientReconciliationBaselines {
    private LenientReconciliationBaselines() {}

    /** Starts a lenient reconciliation baseline in status created. */
    public static LenientReconciliationBaseline newLenientReconciliationBaseline(String code, String label) {
        return new LenientReconciliationBaseline(
                code,
                label,
                "",
                false,
                "",
                0,
                "",
                0,
                "",
                0.0,
                0,
                LenientReconciliationBaselineStatus.CREATED);
    }
}
