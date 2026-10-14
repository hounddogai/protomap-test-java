package com.acme.finance.investor.fund.preference;

public record FallbackFundPreferenceRatioOffsetAdjuster(double weight) implements FallbackFundPreferenceFactor {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(FallbackFundPreference item, double value) {
        return value + item.getRatio() * weight;
    }
}
