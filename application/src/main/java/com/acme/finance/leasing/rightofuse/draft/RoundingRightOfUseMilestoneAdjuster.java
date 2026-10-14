package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRightOfUseMilestoneAdjuster(double step) implements RightOfUseMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RightOfUseMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
