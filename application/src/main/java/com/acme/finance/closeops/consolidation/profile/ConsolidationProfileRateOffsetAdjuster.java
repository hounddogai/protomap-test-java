package com.acme.finance.closeops.consolidation.profile;

public record ConsolidationProfileRateOffsetAdjuster(double weight) implements ConsolidationProfileStep {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(ConsolidationProfile item, double value) {
        return value + item.getRate() * weight;
    }
}
