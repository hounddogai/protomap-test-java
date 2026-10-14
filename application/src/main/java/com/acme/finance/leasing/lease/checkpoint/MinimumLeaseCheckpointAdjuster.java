package com.acme.finance.leasing.lease.checkpoint;

public record MinimumLeaseCheckpointAdjuster(double minimum) implements LeaseCheckpointModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LeaseCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
