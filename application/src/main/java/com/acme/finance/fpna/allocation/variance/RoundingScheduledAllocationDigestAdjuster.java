package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledAllocationDigestAdjuster(double step) implements ScheduledAllocationDigestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledAllocationDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
