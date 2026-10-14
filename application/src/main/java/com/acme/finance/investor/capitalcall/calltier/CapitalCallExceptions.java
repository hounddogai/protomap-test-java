package com.acme.finance.investor.capitalcall.calltier;

public final class CapitalCallExceptions {
    private CapitalCallExceptions() {}

    /** Starts a capital call exception in status planned. */
    public static CapitalCallException newCapitalCallException(String code, String name) {
        return new CapitalCallException(code, name, 0.0, 0, "", "", 0, 0.0, CapitalCallExceptionStatus.PLANNED);
    }
}
