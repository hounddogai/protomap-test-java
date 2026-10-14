package com.acme.finance.taxops.filing.segment;

import java.util.Map;

public record CountryLegacyFilingThresholdAdjuster(
        Map<String, Double> factors) implements LegacyFilingThresholdModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(LegacyFilingThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
