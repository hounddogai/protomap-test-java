package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualLeaseExceptionAdjuster(double step) implements ManualLeaseExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualLeaseException item, double value) {
        return Numbers.roundTo(value, step);
    }
}
