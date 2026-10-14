package com.acme.finance.closeops.consolidation.request;

public record PercentLenientConsolidationAllocationAdjuster(
        double percent) implements LenientConsolidationAllocationModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientConsolidationAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
