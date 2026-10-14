package com.acme.finance.fpna.variance.cycle;

public record MinimumRegionalVarianceAllocationAdjuster(double minimum) implements RegionalVarianceAllocationModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalVarianceAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
