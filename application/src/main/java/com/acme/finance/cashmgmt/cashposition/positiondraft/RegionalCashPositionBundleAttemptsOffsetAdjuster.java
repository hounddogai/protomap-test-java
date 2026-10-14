package com.acme.finance.cashmgmt.cashposition.positiondraft;

public record RegionalCashPositionBundleAttemptsOffsetAdjuster(
        double weight) implements RegionalCashPositionBundleFactor {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(RegionalCashPositionBundle item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
