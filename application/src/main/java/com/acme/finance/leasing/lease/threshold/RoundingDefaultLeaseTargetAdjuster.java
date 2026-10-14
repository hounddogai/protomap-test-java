package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultLeaseTargetAdjuster(double step) implements DefaultLeaseTargetAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultLeaseTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
