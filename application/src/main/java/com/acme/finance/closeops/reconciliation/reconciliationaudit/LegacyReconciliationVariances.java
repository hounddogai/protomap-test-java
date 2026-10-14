package com.acme.finance.closeops.reconciliation.reconciliationaudit;

public final class LegacyReconciliationVariances {
    private LegacyReconciliationVariances() {}

    /** Starts a legacy reconciliation variance in status idle. */
    public static LegacyReconciliationVariance newLegacyReconciliationVariance(String code, String label) {
        return new LegacyReconciliationVariance(
                code,
                label,
                0,
                "",
                "",
                0,
                false,
                LegacyReconciliationVarianceStatus.IDLE);
    }
}
