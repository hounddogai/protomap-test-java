package com.acme.finance.closeops.consolidation.allocation;

public record MinimumFallbackConsolidationAllocationAdjuster(
        double minimum) implements FallbackConsolidationAllocationModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackConsolidationAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
