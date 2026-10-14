package com.acme.finance.leasing.lease.leaserollup;

public record LeaseCycleAttemptsOffsetAdjuster(double weight) implements LeaseCycleModifier {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(LeaseCycle item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
