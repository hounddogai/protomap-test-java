package com.acme.finance.closeops.accrual.rule;

public record PercentWeightedAccrualSnapshotAdjuster(double percent) implements WeightedAccrualSnapshotModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedAccrualSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
