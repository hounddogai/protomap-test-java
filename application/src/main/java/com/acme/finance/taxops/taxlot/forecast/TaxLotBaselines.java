package com.acme.finance.taxops.taxlot.forecast;

public final class TaxLotBaselines {
    private TaxLotBaselines() {}

    /** Starts a tax lot baseline in status requested. */
    public static TaxLotBaseline newTaxLotBaseline(String code, String title) {
        return new TaxLotBaseline(code, title, 0.0, "", "", 0.0, 0, false, TaxLotBaselineStatus.REQUESTED);
    }
}
