package com.acme.finance.investor.nav.checkpoint;

public record CapNavCheckpointAdjuster(double cap) implements NavCheckpointStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NavCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
