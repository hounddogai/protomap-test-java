package com.acme.finance.closeops.accrual.slot;

/** One step of the regional accrual plan calculation. */
public interface RegionalAccrualPlanStep {
    String describe();

    double adjust(RegionalAccrualPlan item, double value);
}
