package com.acme.finance.fpna.allocation.allocationoverride;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationDigestAdjuster(double step) implements AllocationDigestModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
