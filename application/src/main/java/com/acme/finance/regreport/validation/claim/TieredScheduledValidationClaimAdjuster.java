package com.acme.finance.regreport.validation.claim;

import java.util.List;

public record TieredScheduledValidationClaimAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledValidationClaimAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledValidationClaim item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
