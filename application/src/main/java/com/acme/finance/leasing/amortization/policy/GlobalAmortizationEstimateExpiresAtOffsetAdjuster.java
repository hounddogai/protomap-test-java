package com.acme.finance.leasing.amortization.policy;

public record GlobalAmortizationEstimateExpiresAtOffsetAdjuster(
        double weight) implements GlobalAmortizationEstimateFactor {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(GlobalAmortizationEstimate item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
