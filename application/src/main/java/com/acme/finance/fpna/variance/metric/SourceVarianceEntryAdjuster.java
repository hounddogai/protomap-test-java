package com.acme.finance.fpna.variance.metric;

import java.util.Map;

public record SourceVarianceEntryAdjuster(Map<String, Double> factors) implements VarianceEntryModifier {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(VarianceEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
