package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualLeaseRollupAdjuster(double step) implements ManualLeaseRollupFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualLeaseRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
