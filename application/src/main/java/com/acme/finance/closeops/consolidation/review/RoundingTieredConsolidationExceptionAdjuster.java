package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredConsolidationExceptionAdjuster(
        double step) implements TieredConsolidationExceptionModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredConsolidationException item, double value) {
        return Numbers.roundTo(value, step);
    }
}
