package com.acme.finance.leasing.rightofuse.exception;

public record MinimumRightOfUseSummaryAdjuster(double minimum) implements RightOfUseSummaryStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RightOfUseSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
