package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalPoolMilestoneAdjuster(double step) implements GlobalPoolMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalPoolMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
