package com.acme.finance.credit.limitbreach.estimate;

public record PercentStrictLimitBreachEstimateAdjuster(double percent) implements StrictLimitBreachEstimateStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictLimitBreachEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
