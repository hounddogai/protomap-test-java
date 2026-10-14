package com.acme.finance.leasing.amortization.template;

public record MinimumGlobalAmortizationOverrideAdjuster(double minimum) implements GlobalAmortizationOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalAmortizationOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
