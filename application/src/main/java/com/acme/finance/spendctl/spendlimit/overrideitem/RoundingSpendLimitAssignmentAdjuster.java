package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSpendLimitAssignmentAdjuster(double step) implements SpendLimitAssignmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SpendLimitAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
