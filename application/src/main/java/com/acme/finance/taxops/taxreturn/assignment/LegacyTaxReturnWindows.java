package com.acme.finance.taxops.taxreturn.assignment;

public final class LegacyTaxReturnWindows {
    private LegacyTaxReturnWindows() {}

    /** Starts a legacy tax return window in status planned. */
    public static LegacyTaxReturnWindow newLegacyTaxReturnWindow(String code, String name) {
        return new LegacyTaxReturnWindow(
                code,
                name,
                "",
                "",
                0,
                0,
                false,
                0,
                "",
                "",
                LegacyTaxReturnWindowStatus.PLANNED);
    }
}
