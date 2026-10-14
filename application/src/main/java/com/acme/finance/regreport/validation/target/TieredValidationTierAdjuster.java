package com.acme.finance.regreport.validation.target;

import java.util.List;

public record TieredValidationTierAdjuster(List<Double> bounds, List<Double> rates) implements ValidationTierFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ValidationTier item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
