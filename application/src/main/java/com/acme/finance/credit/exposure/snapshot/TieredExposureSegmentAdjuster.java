package com.acme.finance.credit.exposure.snapshot;

import java.util.List;

public record TieredExposureSegmentAdjuster(List<Double> bounds, List<Double> rates) implements ExposureSegmentStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ExposureSegment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
