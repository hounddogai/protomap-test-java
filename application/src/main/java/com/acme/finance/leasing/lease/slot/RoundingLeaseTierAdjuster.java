package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLeaseTierAdjuster(double step) implements LeaseTierModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LeaseTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
