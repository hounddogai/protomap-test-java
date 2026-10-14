package com.acme.finance.spendctl.spendlimit.exception;

/** One step of the spend limit exception calculation. */
public interface SpendLimitExceptionStep {
    String describe();

    double adjust(SpendLimitException item, double value);
}
