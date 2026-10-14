package com.acme.finance.closeops.consolidation.metric;

public record CapStrictConsolidationProfileAdjuster(double cap) implements StrictConsolidationProfileFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictConsolidationProfile item, double value) {
        return Math.min(value, cap);
    }
}
