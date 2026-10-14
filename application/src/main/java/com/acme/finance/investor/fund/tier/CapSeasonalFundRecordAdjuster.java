package com.acme.finance.investor.fund.tier;

public record CapSeasonalFundRecordAdjuster(double cap) implements SeasonalFundRecordModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalFundRecord item, double value) {
        return Math.min(value, cap);
    }
}
