package com.acme.finance.investor.capitalcall.milestone;

public record PercentCapitalCallBatchAdjuster(double percent) implements CapitalCallBatchFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CapitalCallBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
