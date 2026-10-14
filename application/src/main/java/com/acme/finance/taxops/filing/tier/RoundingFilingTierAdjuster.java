package com.acme.finance.taxops.filing.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingTierAdjuster(double step) implements FilingTierFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
