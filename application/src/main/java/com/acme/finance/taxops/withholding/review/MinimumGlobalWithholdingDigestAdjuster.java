package com.acme.finance.taxops.withholding.review;

public record MinimumGlobalWithholdingDigestAdjuster(double minimum) implements GlobalWithholdingDigestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalWithholdingDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
