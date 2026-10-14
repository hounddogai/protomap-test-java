package com.acme.finance.closeops.periodclose.agreement;

public record CapPeriodCloseManifestAdjuster(double cap) implements PeriodCloseManifestStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PeriodCloseManifest item, double value) {
        return Math.min(value, cap);
    }
}
