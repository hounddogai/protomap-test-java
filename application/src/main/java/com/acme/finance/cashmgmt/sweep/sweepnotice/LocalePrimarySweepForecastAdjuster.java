package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.Map;

public record LocalePrimarySweepForecastAdjuster(Map<String, Double> factors) implements PrimarySweepForecastModifier {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(PrimarySweepForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
