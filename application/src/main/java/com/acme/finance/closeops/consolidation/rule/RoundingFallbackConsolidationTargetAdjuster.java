package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackConsolidationTargetAdjuster(double step) implements FallbackConsolidationTargetFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackConsolidationTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
