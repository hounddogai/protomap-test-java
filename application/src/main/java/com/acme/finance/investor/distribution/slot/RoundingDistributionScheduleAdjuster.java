package com.acme.finance.investor.distribution.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDistributionScheduleAdjuster(double step) implements DistributionScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DistributionSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
