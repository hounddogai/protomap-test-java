package com.acme.finance.taxops.taxlot.cycle;

public final class TaxLotThresholds {
    private TaxLotThresholds() {}

    /** Starts a tax lot threshold in status draft. */
    public static TaxLotThreshold newTaxLotThreshold(String code, String label) {
        return new TaxLotThreshold(code, label, false, 0.0, 0, TaxLotThresholdStatus.DRAFT);
    }
}
