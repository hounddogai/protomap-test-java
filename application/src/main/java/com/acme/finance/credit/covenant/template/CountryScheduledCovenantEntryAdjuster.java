package com.acme.finance.credit.covenant.template;

import java.util.Map;

public record CountryScheduledCovenantEntryAdjuster(
        Map<String, Double> factors) implements ScheduledCovenantEntryFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ScheduledCovenantEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
