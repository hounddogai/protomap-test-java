package com.acme.finance.investor.capitalcall.estimate;

public record PercentCapitalCallCheckpointAdjuster(double percent) implements CapitalCallCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CapitalCallCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
