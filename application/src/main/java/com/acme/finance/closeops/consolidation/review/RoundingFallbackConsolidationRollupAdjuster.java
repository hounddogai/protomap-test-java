package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackConsolidationRollupAdjuster(double step) implements FallbackConsolidationRollupFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackConsolidationRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
