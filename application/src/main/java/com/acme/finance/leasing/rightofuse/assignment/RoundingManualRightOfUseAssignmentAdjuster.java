package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualRightOfUseAssignmentAdjuster(double step) implements ManualRightOfUseAssignmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualRightOfUseAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
