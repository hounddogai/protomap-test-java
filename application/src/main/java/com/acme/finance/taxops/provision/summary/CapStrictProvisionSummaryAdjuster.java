package com.acme.finance.taxops.provision.summary;

public record CapStrictProvisionSummaryAdjuster(double cap) implements StrictProvisionSummaryStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictProvisionSummary item, double value) {
        return Math.min(value, cap);
    }
}
