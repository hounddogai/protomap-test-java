package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLeaseExceptionAdjuster(double step) implements LeaseExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LeaseException item, double value) {
        return Numbers.roundTo(value, step);
    }
}
