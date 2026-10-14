package com.acme.finance.credit.limitbreach.breachagreement;

public record CapLenientLimitBreachEstimateAdjuster(double cap) implements LenientLimitBreachEstimateStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientLimitBreachEstimate item, double value) {
        return Math.min(value, cap);
    }
}
