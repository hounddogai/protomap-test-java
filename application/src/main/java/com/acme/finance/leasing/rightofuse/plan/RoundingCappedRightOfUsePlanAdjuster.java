package com.acme.finance.leasing.rightofuse.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedRightOfUsePlanAdjuster(double step) implements CappedRightOfUsePlanFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedRightOfUsePlan item, double value) {
        return Numbers.roundTo(value, step);
    }
}
