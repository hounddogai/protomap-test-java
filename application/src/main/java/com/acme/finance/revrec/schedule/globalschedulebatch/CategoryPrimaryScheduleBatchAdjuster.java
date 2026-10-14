package com.acme.finance.revrec.schedule.globalschedulebatch;

import java.util.Map;

public record CategoryPrimaryScheduleBatchAdjuster(
        Map<String, Double> factors) implements PrimaryScheduleBatchModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(PrimaryScheduleBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
