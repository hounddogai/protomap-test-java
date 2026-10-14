package com.acme.finance.taxops.nexus.nexusdigest;

public record CapNexusAllocationAdjuster(double cap) implements NexusAllocationStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NexusAllocation item, double value) {
        return Math.min(value, cap);
    }
}
