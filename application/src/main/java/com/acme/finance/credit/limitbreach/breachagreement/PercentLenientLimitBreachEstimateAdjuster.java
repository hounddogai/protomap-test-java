package com.acme.finance.credit.limitbreach.breachagreement;

public record PercentLenientLimitBreachEstimateAdjuster(double percent) implements LenientLimitBreachEstimateStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientLimitBreachEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
