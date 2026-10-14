package com.acme.finance.leasing.amortization.notice;

import java.util.List;

public record TieredAmortizationAssignmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AmortizationAssignmentFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AmortizationAssignment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
