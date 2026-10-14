package com.acme.finance.spendctl.spendlimit.exception;

public final class SpendLimitExceptions {
    private SpendLimitExceptions() {}

    /** Starts a spend limit exception in status created. */
    public static SpendLimitException newSpendLimitException(String code, String title) {
        return new SpendLimitException(
                code,
                title,
                0,
                0.0,
                0.0,
                0,
                0.0,
                "",
                0.0,
                0,
                "",
                SpendLimitExceptionStatus.CREATED);
    }
}
