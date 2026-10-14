package com.acme.finance.closeops.accrual.accrualledger;

public record PercentDefaultAccrualSnapshotAdjuster(double percent) implements DefaultAccrualSnapshotStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultAccrualSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
