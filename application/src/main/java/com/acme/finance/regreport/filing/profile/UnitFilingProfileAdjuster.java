package com.acme.finance.regreport.filing.profile;

import java.util.Map;

public record UnitFilingProfileAdjuster(Map<String, Double> factors) implements FilingProfileStep {
    @Override
    public String describe() {
        return "by unit";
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
