package com.acme.finance.leasing.rightofuse.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledRightOfUseAssignmentAdjuster(
        double step) implements ScheduledRightOfUseAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledRightOfUseAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
