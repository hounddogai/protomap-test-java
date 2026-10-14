package com.acme.finance.cashmgmt.pool.score;

import java.util.Map;

public record CountryManualPoolScoreAdjuster(Map<String, Double> factors) implements ManualPoolScoreStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ManualPoolScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
