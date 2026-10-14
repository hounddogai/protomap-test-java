package com.acme.finance.cashmgmt.cashposition.checkpoint;

public record CapScheduledCashPositionCheckpointAdjuster(
        double cap) implements ScheduledCashPositionCheckpointModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledCashPositionCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
