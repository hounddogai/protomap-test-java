package com.acme.finance.investor.fund.proposal;

import java.util.Map;

public record LocaleRollingFundTierAdjuster(Map<String, Double> factors) implements RollingFundTierModifier {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(RollingFundTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
