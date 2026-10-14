package com.acme.finance.fpna.allocation.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictAllocationPolicyAdjuster(double step) implements StrictAllocationPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictAllocationPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
