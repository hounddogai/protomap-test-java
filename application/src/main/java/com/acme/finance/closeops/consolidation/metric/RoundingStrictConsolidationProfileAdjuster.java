package com.acme.finance.closeops.consolidation.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictConsolidationProfileAdjuster(double step) implements StrictConsolidationProfileFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictConsolidationProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
