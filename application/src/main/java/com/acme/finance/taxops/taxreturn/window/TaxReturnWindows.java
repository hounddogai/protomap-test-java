package com.acme.finance.taxops.taxreturn.window;

public final class TaxReturnWindows {
    private TaxReturnWindows() {}

    /** Starts a tax return window in status new. */
    public static TaxReturnWindow newTaxReturnWindow(String code, String name) {
        return new TaxReturnWindow(code, name, "", 0, "", 0, 0, TaxReturnWindowStatus.NEW);
    }
}
