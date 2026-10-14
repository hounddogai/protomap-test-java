package com.acme.finance.fpna.allocation.variance;

import java.util.List;

public record TieredAllocationAssignmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AllocationAssignmentModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AllocationAssignment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
