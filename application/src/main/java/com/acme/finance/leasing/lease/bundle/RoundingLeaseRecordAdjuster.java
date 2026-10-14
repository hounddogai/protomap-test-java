package com.acme.finance.leasing.lease.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLeaseRecordAdjuster(double step) implements LeaseRecordStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LeaseRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
