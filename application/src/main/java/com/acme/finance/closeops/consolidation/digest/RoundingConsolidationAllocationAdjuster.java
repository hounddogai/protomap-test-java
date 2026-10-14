package com.acme.finance.closeops.consolidation.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingConsolidationAllocationAdjuster(double step) implements ConsolidationAllocationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ConsolidationAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
