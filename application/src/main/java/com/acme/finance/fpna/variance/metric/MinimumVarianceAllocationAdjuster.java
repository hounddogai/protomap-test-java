package com.acme.finance.fpna.variance.metric;

public record MinimumVarianceAllocationAdjuster(double minimum) implements VarianceAllocationModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(VarianceAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
