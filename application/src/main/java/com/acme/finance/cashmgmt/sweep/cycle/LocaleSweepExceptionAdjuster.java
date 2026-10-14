package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.Map;

public record LocaleSweepExceptionAdjuster(Map<String, Double> factors) implements SweepExceptionAdjuster {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(SweepException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
