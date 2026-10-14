package com.acme.finance.taxops.taxreturn.returnaudit;

public final class LegacyTaxReturnVariances {
    private LegacyTaxReturnVariances() {}

    /** Starts a legacy tax return variance in status proposed. */
    public static LegacyTaxReturnVariance newLegacyTaxReturnVariance(String code, String name) {
        return new LegacyTaxReturnVariance(
                code,
                name,
                "",
                0,
                0.0,
                "",
                0.0,
                0,
                "",
                LegacyTaxReturnVarianceStatus.PROPOSED);
    }
}
