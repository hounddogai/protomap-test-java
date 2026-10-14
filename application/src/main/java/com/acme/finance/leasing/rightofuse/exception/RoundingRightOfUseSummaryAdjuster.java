package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRightOfUseSummaryAdjuster(double step) implements RightOfUseSummaryStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RightOfUseSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
