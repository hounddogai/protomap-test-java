package com.acme.finance.taxops.withholding.bundle;

public record MinimumWithholdingBundleAdjuster(double minimum) implements WithholdingBundleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WithholdingBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
