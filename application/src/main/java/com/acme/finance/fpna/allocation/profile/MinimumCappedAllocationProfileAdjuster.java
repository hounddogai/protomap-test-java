package com.acme.finance.fpna.allocation.profile;

public record MinimumCappedAllocationProfileAdjuster(double minimum) implements CappedAllocationProfileModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedAllocationProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
