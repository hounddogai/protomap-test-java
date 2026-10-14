package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualPoolScoreAdjuster(double step) implements ManualPoolScoreStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualPoolScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
