package com.acme.finance.closeops.periodclose.window;

public final class PeriodCloseExceptions {
    private PeriodCloseExceptions() {}

    /** Starts a period close exception in status idle. */
    public static PeriodCloseException newPeriodCloseException(String code, String title) {
        return new PeriodCloseException(code, title, 0, 0, 0, 0, "", "", PeriodCloseExceptionStatus.IDLE);
    }
}
