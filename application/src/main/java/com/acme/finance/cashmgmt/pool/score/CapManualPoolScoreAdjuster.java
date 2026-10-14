package com.acme.finance.cashmgmt.pool.score;

public record CapManualPoolScoreAdjuster(double cap) implements ManualPoolScoreStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualPoolScore item, double value) {
        return Math.min(value, cap);
    }
}
