package com.acme.finance.leasing.lease.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLeaseDigestAdjuster(double step) implements LeaseDigestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LeaseDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
