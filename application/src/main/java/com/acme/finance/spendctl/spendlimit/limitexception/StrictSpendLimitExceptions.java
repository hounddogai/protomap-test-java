package com.acme.finance.spendctl.spendlimit.limitexception;

public final class StrictSpendLimitExceptions {
    private StrictSpendLimitExceptions() {}

    /** Starts a strict spend limit exception in status new. */
    public static StrictSpendLimitException newStrictSpendLimitException(String code, String label) {
        return new StrictSpendLimitException(code, label, 0.0, 0.0, false, StrictSpendLimitExceptionStatus.NEW);
    }
}
