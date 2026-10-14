package com.acme.finance.closeops.accrual.quota;

public final class PendingAccrualQuotas {
    private PendingAccrualQuotas() {}

    /** Starts a pending accrual quota in status new. */
    public static PendingAccrualQuota newPendingAccrualQuota(String code, String label) {
        return new PendingAccrualQuota(
                code,
                label,
                "",
                "",
                0,
                false,
                0.0,
                0,
                0.0,
                0.0,
                "",
                PendingAccrualQuotaStatus.NEW);
    }
}
