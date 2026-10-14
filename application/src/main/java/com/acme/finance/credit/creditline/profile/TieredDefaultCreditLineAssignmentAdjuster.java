package com.acme.finance.credit.creditline.profile;

import java.util.List;

public record TieredDefaultCreditLineAssignmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DefaultCreditLineAssignmentStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DefaultCreditLineAssignment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
