package com.acme.finance.taxops.taxreturn.batch;

public record PercentPrimaryTaxReturnDigestAdjuster(double percent) implements PrimaryTaxReturnDigestStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryTaxReturnDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
