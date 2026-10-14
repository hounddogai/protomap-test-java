package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationAssignmentAdjuster(double step) implements AllocationAssignmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
