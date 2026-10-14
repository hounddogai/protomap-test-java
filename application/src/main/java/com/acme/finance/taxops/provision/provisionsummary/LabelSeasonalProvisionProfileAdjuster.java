package com.acme.finance.taxops.provision.provisionsummary;

import java.util.Map;

public record LabelSeasonalProvisionProfileAdjuster(
        Map<String, Double> factors) implements SeasonalProvisionProfileModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(SeasonalProvisionProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
