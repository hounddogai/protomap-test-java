package com.acme.finance.investor.fund.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackFundPreferenceAdjuster(double step) implements FallbackFundPreferenceFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackFundPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
