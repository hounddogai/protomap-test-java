package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.Map;

public record CountryPrimarySpendLimitTargetAdjuster(
        Map<String, Double> factors) implements PrimarySpendLimitTargetStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(PrimarySpendLimitTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
