package com.acme.finance.regreport.filing.window;

public record PercentGlobalFilingSnapshotAdjuster(double percent) implements GlobalFilingSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalFilingSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
