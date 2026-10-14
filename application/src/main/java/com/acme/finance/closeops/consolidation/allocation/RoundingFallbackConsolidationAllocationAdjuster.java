package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackConsolidationAllocationAdjuster(
        double step) implements FallbackConsolidationAllocationModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackConsolidationAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
