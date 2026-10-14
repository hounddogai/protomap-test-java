package com.acme.finance.credit.creditline.budget;

public final class PrimaryCreditLineWindows {
    private PrimaryCreditLineWindows() {}

    /** Starts a primary credit line window in status new. */
    public static PrimaryCreditLineWindow newPrimaryCreditLineWindow(String code, String name) {
        return new PrimaryCreditLineWindow(code, name, "", 0, 0.0, PrimaryCreditLineWindowStatus.NEW);
    }
}
