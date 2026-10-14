package com.acme.finance.cashmgmt.cashposition.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledCashPositionCheckpointAdjuster(
        double step) implements ScheduledCashPositionCheckpointModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledCashPositionCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
