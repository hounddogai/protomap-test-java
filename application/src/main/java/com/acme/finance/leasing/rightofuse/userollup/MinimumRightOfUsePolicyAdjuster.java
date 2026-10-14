package com.acme.finance.leasing.rightofuse.userollup;

public record MinimumRightOfUsePolicyAdjuster(double minimum) implements RightOfUsePolicyAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RightOfUsePolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
