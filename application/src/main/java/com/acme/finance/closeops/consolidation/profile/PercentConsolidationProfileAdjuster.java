package com.acme.finance.closeops.consolidation.profile;

public record PercentConsolidationProfileAdjuster(double percent) implements ConsolidationProfileStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ConsolidationProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
