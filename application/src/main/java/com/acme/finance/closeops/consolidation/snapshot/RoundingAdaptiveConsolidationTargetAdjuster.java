package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveConsolidationTargetAdjuster(double step) implements AdaptiveConsolidationTargetFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveConsolidationTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
