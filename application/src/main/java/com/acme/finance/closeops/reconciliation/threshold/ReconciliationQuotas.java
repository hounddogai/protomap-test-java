package com.acme.finance.closeops.reconciliation.threshold;

public final class ReconciliationQuotas {
    private ReconciliationQuotas() {}

    /** Starts a reconciliation quota in status proposed. */
    public static ReconciliationQuota newReconciliationQuota(String code, String label) {
        return new ReconciliationQuota(
                code,
                label,
                "",
                "",
                0.0,
                "",
                0,
                0.0,
                0.0,
                false,
                0,
                ReconciliationQuotaStatus.PROPOSED);
    }
}
