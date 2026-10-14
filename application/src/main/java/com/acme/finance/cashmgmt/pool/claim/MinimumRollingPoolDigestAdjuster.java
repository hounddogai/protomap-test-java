package com.acme.finance.cashmgmt.pool.claim;

public record MinimumRollingPoolDigestAdjuster(double minimum) implements RollingPoolDigestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingPoolDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
