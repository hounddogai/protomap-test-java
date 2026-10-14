package com.acme.finance.fpna.variance.draft;

import java.util.Map;

public record NameVarianceDraftAdjuster(Map<String, Double> factors) implements VarianceDraftFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(VarianceDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
