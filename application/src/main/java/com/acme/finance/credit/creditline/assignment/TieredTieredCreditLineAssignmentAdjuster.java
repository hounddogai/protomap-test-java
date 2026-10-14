package com.acme.finance.credit.creditline.assignment;

import java.util.List;

public record TieredTieredCreditLineAssignmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TieredCreditLineAssignmentFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TieredCreditLineAssignment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
