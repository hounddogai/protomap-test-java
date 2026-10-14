package com.acme.finance.closeops.accrual.manifest;

public final class WeightedAccrualAudits {
    private WeightedAccrualAudits() {}

    /** Starts a weighted accrual audit in status created. */
    public static WeightedAccrualAudit newWeightedAccrualAudit(String code, String label) {
        return new WeightedAccrualAudit(code, label, 0.0, 0, 0, "", WeightedAccrualAuditStatus.CREATED);
    }
}
