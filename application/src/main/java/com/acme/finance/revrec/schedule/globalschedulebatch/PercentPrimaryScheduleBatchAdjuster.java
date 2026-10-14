package com.acme.finance.revrec.schedule.globalschedulebatch;

public record PercentPrimaryScheduleBatchAdjuster(double percent) implements PrimaryScheduleBatchModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryScheduleBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
