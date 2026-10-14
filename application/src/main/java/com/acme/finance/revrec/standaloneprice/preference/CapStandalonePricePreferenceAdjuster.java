package com.acme.finance.revrec.standaloneprice.preference;

public record CapStandalonePricePreferenceAdjuster(double cap) implements StandalonePricePreferenceFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StandalonePricePreference item, double value) {
        return Math.min(value, cap);
    }
}
