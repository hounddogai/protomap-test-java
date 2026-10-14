package com.acme.finance.cashmgmt.cashposition.checkpoint;

public record PercentScheduledCashPositionCheckpointAdjuster(
        double percent) implements ScheduledCashPositionCheckpointModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledCashPositionCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
