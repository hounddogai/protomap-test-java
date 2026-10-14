package com.acme.finance.revrec.billing.cycle;

public record BillingCycleAttemptsOffsetAdjuster(double weight) implements BillingCycleStep {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(BillingCycle item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
