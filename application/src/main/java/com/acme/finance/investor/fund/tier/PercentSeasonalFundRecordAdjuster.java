package com.acme.finance.investor.fund.tier;

public record PercentSeasonalFundRecordAdjuster(double percent) implements SeasonalFundRecordModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalFundRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
