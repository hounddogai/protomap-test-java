package com.acme.finance.cashmgmt.sweep.score;

public record SweepScoreWindowDaysOffsetAdjuster(double weight) implements SweepScoreAdjuster {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(SweepScore item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
