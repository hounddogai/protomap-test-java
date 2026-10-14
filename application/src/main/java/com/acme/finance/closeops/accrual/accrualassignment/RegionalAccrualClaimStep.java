package com.acme.finance.closeops.accrual.accrualassignment;

/** One step of the regional accrual claim calculation. */
public interface RegionalAccrualClaimStep {
    String describe();

    double adjust(RegionalAccrualClaim item, double value);
}
