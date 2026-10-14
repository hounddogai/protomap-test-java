package com.acme.finance.leasing.amortization.amortizationoverride;

public record MinimumManualAmortizationBundleAdjuster(double minimum) implements ManualAmortizationBundleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualAmortizationBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
