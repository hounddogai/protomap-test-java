package com.acme.finance.leasing.lease.rollup;

public record MinimumLeaseTargetAdjuster(double minimum) implements LeaseTargetModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LeaseTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
