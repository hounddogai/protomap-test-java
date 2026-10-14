package com.acme.finance.credit.limitbreach.breachagreement;

public record LenientLimitBreachEstimateAttemptsOffsetAdjuster(
        double weight) implements LenientLimitBreachEstimateStep {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(LenientLimitBreachEstimate item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
