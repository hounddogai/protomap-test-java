package com.acme.finance.closeops.consolidation.profile;

public record MinimumConsolidationProfileAdjuster(double minimum) implements ConsolidationProfileStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ConsolidationProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
