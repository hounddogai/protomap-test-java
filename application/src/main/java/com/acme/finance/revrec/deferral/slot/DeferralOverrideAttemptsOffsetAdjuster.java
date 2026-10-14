package com.acme.finance.revrec.deferral.slot;

public record DeferralOverrideAttemptsOffsetAdjuster(double weight) implements DeferralOverrideStep {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(DeferralOverride item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
