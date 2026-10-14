package com.acme.finance.taxops.taxlot.preference;

public final class PrimaryTaxLotThresholds {
    private PrimaryTaxLotThresholds() {}

    /** Starts a primary tax lot threshold in status new. */
    public static PrimaryTaxLotThreshold newPrimaryTaxLotThreshold(String code, String title) {
        return new PrimaryTaxLotThreshold(code, title, 0, 0, 0, "", 0.0, "", 0.0, "", PrimaryTaxLotThresholdStatus.NEW);
    }
}
