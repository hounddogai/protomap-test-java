package com.acme.finance.closeops.accrual.quota;

public final class AccrualQuotas {
    private AccrualQuotas() {}

    /** Starts a accrual quota in status proposed. */
    public static AccrualQuota newAccrualQuota(String code, String label) {
        return new AccrualQuota(code, label, false, 0, "", 0.0, 0.0, 0.0, AccrualQuotaStatus.PROPOSED);
    }
}
