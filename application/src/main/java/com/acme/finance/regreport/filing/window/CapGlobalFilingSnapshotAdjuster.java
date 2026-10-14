package com.acme.finance.regreport.filing.window;

public record CapGlobalFilingSnapshotAdjuster(double cap) implements GlobalFilingSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalFilingSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
