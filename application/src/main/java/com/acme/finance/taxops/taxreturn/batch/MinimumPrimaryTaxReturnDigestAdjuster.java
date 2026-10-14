package com.acme.finance.taxops.taxreturn.batch;

public record MinimumPrimaryTaxReturnDigestAdjuster(double minimum) implements PrimaryTaxReturnDigestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryTaxReturnDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
