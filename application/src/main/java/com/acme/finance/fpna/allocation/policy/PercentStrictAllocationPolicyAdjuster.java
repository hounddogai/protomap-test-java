package com.acme.finance.fpna.allocation.policy;

public record PercentStrictAllocationPolicyAdjuster(double percent) implements StrictAllocationPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictAllocationPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
