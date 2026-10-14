package com.acme.finance.closeops.consolidation.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalConsolidationRollupAdjuster(double step) implements SeasonalConsolidationRollupFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalConsolidationRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
