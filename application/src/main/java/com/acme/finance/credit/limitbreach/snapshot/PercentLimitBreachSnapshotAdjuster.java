package com.acme.finance.credit.limitbreach.snapshot;

public record PercentLimitBreachSnapshotAdjuster(double percent) implements LimitBreachSnapshotFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LimitBreachSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
