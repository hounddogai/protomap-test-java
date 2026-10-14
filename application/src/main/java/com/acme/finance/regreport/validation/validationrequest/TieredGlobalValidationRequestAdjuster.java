package com.acme.finance.regreport.validation.validationrequest;

import java.util.List;

public record TieredGlobalValidationRequestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements GlobalValidationRequestStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(GlobalValidationRequest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
