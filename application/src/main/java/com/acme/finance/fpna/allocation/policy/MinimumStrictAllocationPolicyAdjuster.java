package com.acme.finance.fpna.allocation.policy;

public record MinimumStrictAllocationPolicyAdjuster(double minimum) implements StrictAllocationPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictAllocationPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
