package com.acme.finance.fpna.variance.draft;

import java.util.List;

public record TieredVarianceDraftAdjuster(List<Double> bounds, List<Double> rates) implements VarianceDraftFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(VarianceDraft item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
