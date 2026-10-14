package com.acme.finance.closeops.reconciliation.threshold;

public final class GlobalReconciliationThresholds {
    private GlobalReconciliationThresholds() {}

    /** Starts a global reconciliation threshold in status requested. */
    public static GlobalReconciliationThreshold newGlobalReconciliationThreshold(String code, String label) {
        return new GlobalReconciliationThreshold(
                code,
                label,
                0,
                "",
                0,
                "",
                "",
                "",
                0.0,
                GlobalReconciliationThresholdStatus.REQUESTED);
    }
}
