package com.acme.finance.closeops.consolidation.consolidationprofile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingConsolidationTierAdjuster(double step) implements ConsolidationTierFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ConsolidationTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
