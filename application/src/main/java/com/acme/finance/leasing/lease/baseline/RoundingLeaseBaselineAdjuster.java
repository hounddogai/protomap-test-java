package com.acme.finance.leasing.lease.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLeaseBaselineAdjuster(double step) implements LeaseBaselineFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LeaseBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
