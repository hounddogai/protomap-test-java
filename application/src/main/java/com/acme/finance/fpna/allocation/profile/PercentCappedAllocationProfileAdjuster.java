package com.acme.finance.fpna.allocation.profile;

public record PercentCappedAllocationProfileAdjuster(double percent) implements CappedAllocationProfileModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedAllocationProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
