package com.acme.finance.credit.limitbreach.milestone;

public final class LimitBreachExceptions {
    private LimitBreachExceptions() {}

    /** Starts a limit breach exception in status idle. */
    public static LimitBreachException newLimitBreachException(String code, String name) {
        return new LimitBreachException(code, name, false, 0.0, "", LimitBreachExceptionStatus.IDLE);
    }
}
