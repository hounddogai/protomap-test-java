package com.acme.finance.leasing.rightofuse.snapshot;

public record MinimumRightOfUsePlanAdjuster(double minimum) implements RightOfUsePlanModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RightOfUsePlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
