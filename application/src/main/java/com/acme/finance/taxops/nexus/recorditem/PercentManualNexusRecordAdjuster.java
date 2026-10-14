package com.acme.finance.taxops.nexus.recorditem;

public record PercentManualNexusRecordAdjuster(double percent) implements ManualNexusRecordStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualNexusRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
