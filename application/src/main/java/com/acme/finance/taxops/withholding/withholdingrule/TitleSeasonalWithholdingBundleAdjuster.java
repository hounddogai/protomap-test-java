package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.Map;

public record TitleSeasonalWithholdingBundleAdjuster(
        Map<String, Double> factors) implements SeasonalWithholdingBundleFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(SeasonalWithholdingBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
