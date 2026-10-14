package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.Map;

public record TitleScheduledStatutoryReturnRecordAdjuster(
        Map<String, Double> factors) implements ScheduledStatutoryReturnRecordStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ScheduledStatutoryReturnRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
