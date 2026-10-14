package com.acme.finance.fpna.allocation.variance;

public record MinimumScheduledAllocationDigestAdjuster(double minimum) implements ScheduledAllocationDigestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledAllocationDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
