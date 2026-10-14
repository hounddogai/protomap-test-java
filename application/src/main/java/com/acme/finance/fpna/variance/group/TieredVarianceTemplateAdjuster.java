package com.acme.finance.fpna.variance.group;

import java.util.List;

public record TieredVarianceTemplateAdjuster(List<Double> bounds, List<Double> rates) implements VarianceTemplateStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(VarianceTemplate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
