package com.acme.finance.credit.rating.cycle;

import java.util.Map;

public record NameManualRatingEntryAdjuster(Map<String, Double> factors) implements ManualRatingEntryStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ManualRatingEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
