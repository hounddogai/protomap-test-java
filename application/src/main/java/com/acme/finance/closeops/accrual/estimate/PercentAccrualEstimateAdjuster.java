package com.acme.finance.closeops.accrual.estimate;

public record PercentAccrualEstimateAdjuster(double percent) implements AccrualEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AccrualEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
