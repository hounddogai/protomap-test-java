package com.acme.finance.cashmgmt.cashposition.agreement;

public record PrimaryCashPositionManifestAttemptsOffsetAdjuster(
        double weight) implements PrimaryCashPositionManifestFactor {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(PrimaryCashPositionManifest item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
