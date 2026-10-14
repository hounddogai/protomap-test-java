package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.Map;

public record SegmentWeightedTaxReturnForecastAdjuster(
        Map<String, Double> factors) implements WeightedTaxReturnForecastStep {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(WeightedTaxReturnForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
