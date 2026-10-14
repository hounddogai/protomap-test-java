package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualLeaseBaselineAdjuster(double step) implements ManualLeaseBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualLeaseBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
