package com.acme.finance.leasing.rightofuse.metric;

public record MinimumRightOfUseBundleAdjuster(double minimum) implements RightOfUseBundleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RightOfUseBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
