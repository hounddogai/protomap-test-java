package com.acme.finance.regreport.validation.reservation;

import java.util.List;

public record TieredValidationBatchAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ValidationBatchAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ValidationBatch item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
