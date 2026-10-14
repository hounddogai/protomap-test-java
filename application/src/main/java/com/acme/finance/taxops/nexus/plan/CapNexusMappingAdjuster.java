package com.acme.finance.taxops.nexus.plan;

public record CapNexusMappingAdjuster(double cap) implements NexusMappingStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NexusMapping item, double value) {
        return Math.min(value, cap);
    }
}
