package com.acme.finance.regreport.filing.snapshot;

import java.util.Map;

public record CountryFilingPreferenceAdjuster(Map<String, Double> factors) implements FilingPreferenceModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(FilingPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
