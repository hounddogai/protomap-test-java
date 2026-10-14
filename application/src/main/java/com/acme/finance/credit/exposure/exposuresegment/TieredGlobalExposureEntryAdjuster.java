package com.acme.finance.credit.exposure.exposuresegment;

import java.util.List;

public record TieredGlobalExposureEntryAdjuster(
        List<Double> bounds,
        List<Double> rates) implements GlobalExposureEntryModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(GlobalExposureEntry item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
