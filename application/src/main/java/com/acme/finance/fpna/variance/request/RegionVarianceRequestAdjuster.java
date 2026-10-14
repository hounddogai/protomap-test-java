package com.acme.finance.fpna.variance.request;

import java.util.Map;

public record RegionVarianceRequestAdjuster(Map<String, Double> factors) implements VarianceRequestFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(VarianceRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
