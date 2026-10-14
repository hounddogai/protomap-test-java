package com.acme.finance.investor.allocation.metric;

public record MinimumAllocationMetricAdjuster(double minimum) implements AllocationMetricModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
