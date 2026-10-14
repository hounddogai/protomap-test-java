package com.acme.finance.regreport.validation.proposal;

import java.util.List;

public record TieredValidationEntryAdjuster(List<Double> bounds, List<Double> rates) implements ValidationEntryFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ValidationEntry item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
