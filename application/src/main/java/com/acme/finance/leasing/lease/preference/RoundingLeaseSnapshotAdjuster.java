package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLeaseSnapshotAdjuster(double step) implements LeaseSnapshotFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LeaseSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
