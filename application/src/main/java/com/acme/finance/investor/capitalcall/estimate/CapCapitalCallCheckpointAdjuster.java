package com.acme.finance.investor.capitalcall.estimate;

public record CapCapitalCallCheckpointAdjuster(double cap) implements CapitalCallCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CapitalCallCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
