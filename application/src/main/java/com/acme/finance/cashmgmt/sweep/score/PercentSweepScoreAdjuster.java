package com.acme.finance.cashmgmt.sweep.score;

public record PercentSweepScoreAdjuster(double percent) implements SweepScoreAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SweepScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
