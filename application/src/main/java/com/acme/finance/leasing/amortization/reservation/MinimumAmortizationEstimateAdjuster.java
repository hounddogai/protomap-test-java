package com.acme.finance.leasing.amortization.reservation;

public record MinimumAmortizationEstimateAdjuster(double minimum) implements AmortizationEstimateFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AmortizationEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
