package com.acme.finance.spendctl.spendlimit.proposal;

/** One step of the primary spend limit target calculation. */
public interface PrimarySpendLimitTargetStep {
    String describe();

    double adjust(PrimarySpendLimitTarget item, double value);
}
