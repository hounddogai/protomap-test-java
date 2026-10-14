package com.acme.finance.taxops.taxlot.forecast;

import java.util.Map;

public record TitleScheduledTaxLotCheckpointAdjuster(
        Map<String, Double> factors) implements ScheduledTaxLotCheckpointAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ScheduledTaxLotCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
