package com.acme.finance.taxops.taxreturn.profile;

public final class StrictTaxReturnOverrides {
    private StrictTaxReturnOverrides() {}

    /** Starts a strict tax return override in status new. */
    public static StrictTaxReturnOverride newStrictTaxReturnOverride(String code, String label) {
        return new StrictTaxReturnOverride(
                code,
                label,
                "",
                0.0,
                "",
                "",
                0.0,
                0.0,
                "",
                "",
                0.0,
                StrictTaxReturnOverrideStatus.NEW);
    }
}
