package com.acme.finance.investor.capitalcall.policy;

public record CapitalCallBundleRetriesOffsetAdjuster(double weight) implements CapitalCallBundleStep {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(CapitalCallBundle item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
