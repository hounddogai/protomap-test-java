package com.acme.finance.closeops.consolidation.consolidationtarget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingConsolidationThresholdAdjuster(double step) implements ConsolidationThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ConsolidationThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
