package com.acme.finance.taxops.taxreturn.summary;

public final class TaxReturnBaselines {
    private TaxReturnBaselines() {}

    /** Starts a tax return baseline in status idle. */
    public static TaxReturnBaseline newTaxReturnBaseline(String code, String title) {
        return new TaxReturnBaseline(code, title, 0.0, "", 0.0, TaxReturnBaselineStatus.IDLE);
    }
}
