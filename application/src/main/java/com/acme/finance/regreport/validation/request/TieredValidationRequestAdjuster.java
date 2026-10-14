package com.acme.finance.regreport.validation.request;

import java.util.List;

public record TieredValidationRequestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ValidationRequestStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ValidationRequest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
