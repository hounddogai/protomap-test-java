package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.Map;

public record LocaleSeasonalSpendLimitBatchAdjuster(
        Map<String, Double> factors) implements SeasonalSpendLimitBatchModifier {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(SeasonalSpendLimitBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
