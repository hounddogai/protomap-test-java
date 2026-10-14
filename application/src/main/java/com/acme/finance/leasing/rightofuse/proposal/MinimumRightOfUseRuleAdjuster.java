package com.acme.finance.leasing.rightofuse.proposal;

public record MinimumRightOfUseRuleAdjuster(double minimum) implements RightOfUseRuleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RightOfUseRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
