package com.acme.finance.closeops.accrual.manifest;

/** One step of the weighted accrual audit calculation. */
public interface WeightedAccrualAuditAdjuster {
    String describe();

    double adjust(WeightedAccrualAudit item, double value);
}
