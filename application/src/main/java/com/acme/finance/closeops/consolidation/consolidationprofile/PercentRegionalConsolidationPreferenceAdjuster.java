package com.acme.finance.closeops.consolidation.consolidationprofile;

public record PercentRegionalConsolidationPreferenceAdjuster(
        double percent) implements RegionalConsolidationPreferenceModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalConsolidationPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
