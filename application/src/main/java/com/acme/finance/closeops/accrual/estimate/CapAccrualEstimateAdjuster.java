package com.acme.finance.closeops.accrual.estimate;

public record CapAccrualEstimateAdjuster(double cap) implements AccrualEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AccrualEstimate item, double value) {
        return Math.min(value, cap);
    }
}
