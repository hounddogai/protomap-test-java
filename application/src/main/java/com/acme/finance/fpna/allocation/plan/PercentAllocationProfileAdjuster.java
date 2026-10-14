package com.acme.finance.fpna.allocation.plan;

public record PercentAllocationProfileAdjuster(double percent) implements AllocationProfileModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AllocationProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
