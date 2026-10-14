package com.acme.finance.fpna.allocation.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationRollupAdjuster(double step) implements AllocationRollupModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
