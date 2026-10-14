package com.acme.finance.regreport.statutoryreturn.threshold;

public record StatutoryReturnBundleRetriesOffsetAdjuster(double weight) implements StatutoryReturnBundleFactor {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(StatutoryReturnBundle item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
