package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingConsolidationScoreAdjuster(double step) implements ConsolidationScoreModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ConsolidationScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
