package com.acme.finance.taxops.taxreturn.template;

public final class TaxReturnOverrides {
    private TaxReturnOverrides() {}

    /** Starts a tax return override in status planned. */
    public static TaxReturnOverride newTaxReturnOverride(String code, String title) {
        return new TaxReturnOverride(code, title, "", 0.0, "", 0.0, "", 0, 0, TaxReturnOverrideStatus.PLANNED);
    }
}
