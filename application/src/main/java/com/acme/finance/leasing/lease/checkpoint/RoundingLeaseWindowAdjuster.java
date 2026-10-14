package com.acme.finance.leasing.lease.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLeaseWindowAdjuster(double step) implements LeaseWindowAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LeaseWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
