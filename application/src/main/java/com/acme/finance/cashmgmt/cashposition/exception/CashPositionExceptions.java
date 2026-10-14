package com.acme.finance.cashmgmt.cashposition.exception;

public final class CashPositionExceptions {
    private CashPositionExceptions() {}

    /** Starts a cash position exception in status planned. */
    public static CashPositionException newCashPositionException(String code, String name) {
        return new CashPositionException(code, name, 0.0, 0.0, 0.0, 0, "", "", CashPositionExceptionStatus.PLANNED);
    }
}
