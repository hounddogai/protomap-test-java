package com.acme.finance.credit.covenant.covenantrecord;

public record LegacyCovenantTargetRetriesOffsetAdjuster(double weight) implements LegacyCovenantTargetStep {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(LegacyCovenantTarget item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
