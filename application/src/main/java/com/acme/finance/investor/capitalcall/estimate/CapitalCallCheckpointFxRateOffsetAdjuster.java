package com.acme.finance.investor.capitalcall.estimate;

public record CapitalCallCheckpointFxRateOffsetAdjuster(double weight) implements CapitalCallCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(CapitalCallCheckpoint item, double value) {
        return value + item.getFxRate() * weight;
    }
}
