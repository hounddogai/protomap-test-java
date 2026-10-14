package com.acme.finance.leasing.amortization.reservation;

public record PercentAmortizationEstimateAdjuster(double percent) implements AmortizationEstimateFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AmortizationEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
