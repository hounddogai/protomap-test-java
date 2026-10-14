package com.acme.finance.credit.limitbreach.estimate;

public record CapStrictLimitBreachEstimateAdjuster(double cap) implements StrictLimitBreachEstimateStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictLimitBreachEstimate item, double value) {
        return Math.min(value, cap);
    }
}
