package com.acme.finance.taxops.nexus.schedule;

public record CapPendingNexusMappingAdjuster(double cap) implements PendingNexusMappingStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingNexusMapping item, double value) {
        return Math.min(value, cap);
    }
}
