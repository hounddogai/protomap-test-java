package com.acme.finance.leasing.amortization.policy;

public record CapGlobalAmortizationEstimateAdjuster(double cap) implements GlobalAmortizationEstimateFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalAmortizationEstimate item, double value) {
        return Math.min(value, cap);
    }
}
