package com.acme.finance.taxops.taxlot.batch;

public final class DefaultTaxLotVariances {
    private DefaultTaxLotVariances() {}

    /** Starts a default tax lot variance in status created. */
    public static DefaultTaxLotVariance newDefaultTaxLotVariance(String code, String label) {
        return new DefaultTaxLotVariance(
                code,
                label,
                0,
                0.0,
                0,
                0,
                "",
                "",
                0,
                0.0,
                0.0,
                DefaultTaxLotVarianceStatus.CREATED);
    }
}
