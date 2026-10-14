package com.acme.finance.closeops.consolidation.metric;

public record MinimumStrictConsolidationProfileAdjuster(double minimum) implements StrictConsolidationProfileFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictConsolidationProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
