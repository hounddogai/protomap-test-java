package com.acme.finance.taxops.taxlot.variance;

public final class TaxLotVariances {
    private TaxLotVariances() {}

    /** Starts a tax lot variance in status created. */
    public static TaxLotVariance newTaxLotVariance(String code, String label) {
        return new TaxLotVariance(code, label, 0, 0.0, false, TaxLotVarianceStatus.CREATED);
    }
}
