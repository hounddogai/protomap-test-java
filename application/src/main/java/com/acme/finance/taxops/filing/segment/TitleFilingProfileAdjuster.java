package com.acme.finance.taxops.filing.segment;

import java.util.Map;

public record TitleFilingProfileAdjuster(Map<String, Double> factors) implements FilingProfileStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(FilingProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
