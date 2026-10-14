package com.acme.finance.regreport.filing.checkpoint;

public record PercentFilingSnapshotAdjuster(double percent) implements FilingSnapshotStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FilingSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
