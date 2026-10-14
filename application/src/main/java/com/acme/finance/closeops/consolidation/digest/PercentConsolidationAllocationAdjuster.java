package com.acme.finance.closeops.consolidation.digest;

public record PercentConsolidationAllocationAdjuster(double percent) implements ConsolidationAllocationStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ConsolidationAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
