package com.acme.finance.closeops.periodclose.closeallocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictPeriodCloseMilestoneAdjuster(double step) implements StrictPeriodCloseMilestoneFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictPeriodCloseMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
