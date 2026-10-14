package com.acme.finance.revrec.standaloneprice.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStandalonePricePreferenceAdjuster(double step) implements StandalonePricePreferenceFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StandalonePricePreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
