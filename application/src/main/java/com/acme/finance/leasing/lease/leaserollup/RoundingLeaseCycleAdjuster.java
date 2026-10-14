package com.acme.finance.leasing.lease.leaserollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLeaseCycleAdjuster(double step) implements LeaseCycleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LeaseCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
