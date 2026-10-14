package com.acme.finance.taxops.taxreturn.metric;

public record PercentTaxReturnDigestAdjuster(double percent) implements TaxReturnDigestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxReturnDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
