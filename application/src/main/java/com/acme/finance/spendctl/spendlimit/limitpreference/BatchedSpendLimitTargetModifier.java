package com.acme.finance.spendctl.spendlimit.limitpreference;

/** One step of the batched spend limit target calculation. */
public interface BatchedSpendLimitTargetModifier {
    String describe();

    double adjust(BatchedSpendLimitTarget item, double value);
}
