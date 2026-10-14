package com.acme.finance.regreport.filing.checkpoint;

public record MinimumFilingSnapshotAdjuster(double minimum) implements FilingSnapshotStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
