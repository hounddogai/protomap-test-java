package com.acme.finance.leasing.amortization.template;

public record MinimumAmortizationProfileAdjuster(double minimum) implements AmortizationProfileAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AmortizationProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
