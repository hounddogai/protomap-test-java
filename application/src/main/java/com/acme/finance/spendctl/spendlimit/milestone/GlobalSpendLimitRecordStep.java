package com.acme.finance.spendctl.spendlimit.milestone;

/** One step of the global spend limit record calculation. */
public interface GlobalSpendLimitRecordStep {
    String describe();

    double adjust(GlobalSpendLimitRecord item, double value);
}
