package com.acme.finance.regreport.validation.policy;

import java.util.List;

public record TieredTieredValidationSegmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TieredValidationSegmentStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TieredValidationSegment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
