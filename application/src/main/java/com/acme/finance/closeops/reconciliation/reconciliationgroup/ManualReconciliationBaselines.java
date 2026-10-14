package com.acme.finance.closeops.reconciliation.reconciliationgroup;

public final class ManualReconciliationBaselines {
    private ManualReconciliationBaselines() {}

    /** Starts a manual reconciliation baseline in status proposed. */
    public static ManualReconciliationBaseline newManualReconciliationBaseline(String code, String title) {
        return new ManualReconciliationBaseline(code, title, "", "", 0.0, ManualReconciliationBaselineStatus.PROPOSED);
    }
}
