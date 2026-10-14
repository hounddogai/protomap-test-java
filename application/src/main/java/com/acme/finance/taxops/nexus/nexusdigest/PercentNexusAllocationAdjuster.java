package com.acme.finance.taxops.nexus.nexusdigest;

public record PercentNexusAllocationAdjuster(double percent) implements NexusAllocationStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NexusAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
