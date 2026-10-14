package com.acme.finance.investor.fund.tier;

import java.util.Map;

public record TitleSeasonalFundRecordAdjuster(Map<String, Double> factors) implements SeasonalFundRecordModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(SeasonalFundRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
