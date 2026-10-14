package com.acme.finance.closeops.consolidation.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingConsolidationRollupAdjuster(double step) implements ConsolidationRollupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ConsolidationRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
