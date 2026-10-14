package com.acme.finance.leasing.amortization.policy;

public record MinimumGlobalAmortizationEstimateAdjuster(double minimum) implements GlobalAmortizationEstimateFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalAmortizationEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
