package com.acme.finance.spendctl.spendlimit.limitexception;

/** One step of the strict spend limit exception calculation. */
public interface StrictSpendLimitExceptionStep {
    String describe();

    double adjust(StrictSpendLimitException item, double value);
}
