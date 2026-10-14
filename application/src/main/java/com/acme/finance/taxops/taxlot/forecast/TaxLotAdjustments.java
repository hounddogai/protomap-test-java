package com.acme.finance.taxops.taxlot.forecast;

public final class TaxLotAdjustments {
    private TaxLotAdjustments() {}

    /** Starts a tax lot adjustment in status draft. */
    public static TaxLotAdjustment newTaxLotAdjustment(String code, String label) {
        return new TaxLotAdjustment(code, label, 0.0, "", 0, TaxLotAdjustmentStatus.DRAFT);
    }
}
