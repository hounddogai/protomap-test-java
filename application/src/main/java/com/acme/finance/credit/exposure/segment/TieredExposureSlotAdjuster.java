package com.acme.finance.credit.exposure.segment;

import java.util.List;

public record TieredExposureSlotAdjuster(List<Double> bounds, List<Double> rates) implements ExposureSlotAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ExposureSlot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
