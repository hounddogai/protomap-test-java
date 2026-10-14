package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationMetricAdjuster(double step) implements AllocationMetricModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
