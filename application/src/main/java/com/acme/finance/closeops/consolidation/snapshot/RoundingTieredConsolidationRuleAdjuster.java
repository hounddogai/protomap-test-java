package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredConsolidationRuleAdjuster(double step) implements TieredConsolidationRuleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredConsolidationRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
