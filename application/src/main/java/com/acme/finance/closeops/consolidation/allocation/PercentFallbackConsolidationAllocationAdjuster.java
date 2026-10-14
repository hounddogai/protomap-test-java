package com.acme.finance.closeops.consolidation.allocation;

public record PercentFallbackConsolidationAllocationAdjuster(
        double percent) implements FallbackConsolidationAllocationModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackConsolidationAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
