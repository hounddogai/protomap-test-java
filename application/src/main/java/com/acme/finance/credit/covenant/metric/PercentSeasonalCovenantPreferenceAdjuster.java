package com.acme.finance.credit.covenant.metric;

public record PercentSeasonalCovenantPreferenceAdjuster(double percent) implements SeasonalCovenantPreferenceStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalCovenantPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
