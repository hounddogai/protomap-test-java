package com.acme.finance.credit.creditline.bundle;

public record MinimumCreditLineBundleAdjuster(double minimum) implements CreditLineBundleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CreditLineBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
