package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSweepScoreAdjuster(double step) implements SweepScoreAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SweepScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
