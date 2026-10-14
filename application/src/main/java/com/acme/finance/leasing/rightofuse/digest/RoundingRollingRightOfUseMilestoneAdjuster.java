package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingRightOfUseMilestoneAdjuster(double step) implements RollingRightOfUseMilestoneModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingRightOfUseMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
