package com.acme.finance.fpna.allocation.variance;

public record CapScheduledAllocationDigestAdjuster(double cap) implements ScheduledAllocationDigestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledAllocationDigest item, double value) {
        return Math.min(value, cap);
    }
}
