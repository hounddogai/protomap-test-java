package com.acme.finance.leasing.amortization.policy;

public record PercentGlobalAmortizationEstimateAdjuster(double percent) implements GlobalAmortizationEstimateFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalAmortizationEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
