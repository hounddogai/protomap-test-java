package com.acme.finance.spendctl.spendlimit.milestone;

import java.util.Map;

public record CountryGlobalSpendLimitRecordAdjuster(Map<String, Double> factors) implements GlobalSpendLimitRecordStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(GlobalSpendLimitRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
