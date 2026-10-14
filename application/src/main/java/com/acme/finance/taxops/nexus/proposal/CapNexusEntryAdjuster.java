package com.acme.finance.taxops.nexus.proposal;

public record CapNexusEntryAdjuster(double cap) implements NexusEntryFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NexusEntry item, double value) {
        return Math.min(value, cap);
    }
}
