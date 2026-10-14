package com.acme.finance.leasing.lease.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLeaseMappingAdjuster(double step) implements LeaseMappingAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LeaseMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
