package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalConsolidationRollupAdjuster(double step) implements GlobalConsolidationRollupModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalConsolidationRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
