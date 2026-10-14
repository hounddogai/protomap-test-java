package com.acme.finance.spendctl.spendlimit.proposal;

/** One step of the primary spend limit quota calculation. */
public interface PrimarySpendLimitQuotaAdjuster {
    String describe();

    double adjust(PrimarySpendLimitQuota item, double value);
}
