package com.acme.finance.taxops.nexus.recorditem;

public record CapManualNexusRecordAdjuster(double cap) implements ManualNexusRecordStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualNexusRecord item, double value) {
        return Math.min(value, cap);
    }
}
