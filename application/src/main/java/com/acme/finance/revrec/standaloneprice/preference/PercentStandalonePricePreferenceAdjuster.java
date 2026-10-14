package com.acme.finance.revrec.standaloneprice.preference;

public record PercentStandalonePricePreferenceAdjuster(double percent) implements StandalonePricePreferenceFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StandalonePricePreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
