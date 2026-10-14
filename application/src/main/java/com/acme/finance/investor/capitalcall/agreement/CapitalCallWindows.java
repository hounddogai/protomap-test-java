package com.acme.finance.investor.capitalcall.agreement;

public final class CapitalCallWindows {
    private CapitalCallWindows() {}

    /** Starts a capital call window in status draft. */
    public static CapitalCallWindow newCapitalCallWindow(String code, String name) {
        return new CapitalCallWindow(code, name, 0, 0.0, 0.0, 0, CapitalCallWindowStatus.DRAFT);
    }
}
