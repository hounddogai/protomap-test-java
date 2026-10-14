package com.acme.finance.leasing.amortization.policy;

public record MinimumRegionalAmortizationProfileAdjuster(
        double minimum) implements RegionalAmortizationProfileModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalAmortizationProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
