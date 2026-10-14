package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.List;

public record TieredPrimaryAccrualAssignmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryAccrualAssignmentStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryAccrualAssignment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
