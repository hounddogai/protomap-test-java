package com.acme.finance.taxops.nexus.nexusdigest;

public record MinimumNexusAllocationAdjuster(double minimum) implements NexusAllocationStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(NexusAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
