package com.acme.finance.fpna.planversion.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPlanVersionMetricAdjuster(double step) implements PlanVersionMetricAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PlanVersionMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
