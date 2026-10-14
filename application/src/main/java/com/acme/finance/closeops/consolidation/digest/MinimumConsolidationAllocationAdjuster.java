package com.acme.finance.closeops.consolidation.digest;

public record MinimumConsolidationAllocationAdjuster(double minimum) implements ConsolidationAllocationStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ConsolidationAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
