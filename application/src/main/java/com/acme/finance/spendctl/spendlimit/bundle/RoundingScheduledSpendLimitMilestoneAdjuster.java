package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledSpendLimitMilestoneAdjuster(
        double step) implements ScheduledSpendLimitMilestoneModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledSpendLimitMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
