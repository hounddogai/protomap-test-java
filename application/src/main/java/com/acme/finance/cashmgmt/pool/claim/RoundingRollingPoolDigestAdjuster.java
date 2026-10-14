package com.acme.finance.cashmgmt.pool.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingPoolDigestAdjuster(double step) implements RollingPoolDigestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingPoolDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
