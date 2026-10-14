package com.acme.finance.taxops.nexus.entry;

public record CapNexusRequestAdjuster(double cap) implements NexusRequestStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NexusRequest item, double value) {
        return Math.min(value, cap);
    }
}
