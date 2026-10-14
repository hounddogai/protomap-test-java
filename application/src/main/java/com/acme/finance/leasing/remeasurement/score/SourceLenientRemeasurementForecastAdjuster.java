package com.acme.finance.leasing.remeasurement.score;

import java.util.Map;

public record SourceLenientRemeasurementForecastAdjuster(
        Map<String, Double> factors) implements LenientRemeasurementForecastStep {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(LenientRemeasurementForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
