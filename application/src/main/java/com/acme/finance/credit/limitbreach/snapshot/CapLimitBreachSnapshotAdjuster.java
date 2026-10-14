package com.acme.finance.credit.limitbreach.snapshot;

public record CapLimitBreachSnapshotAdjuster(double cap) implements LimitBreachSnapshotFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LimitBreachSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
