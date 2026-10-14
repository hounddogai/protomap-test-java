package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledHeadcountPlanMetricAdjuster(
        double step) implements ScheduledHeadcountPlanMetricAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledHeadcountPlanMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
