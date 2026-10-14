package com.acme.finance.leasing.rightofuse.assignment;

public record MinimumRightOfUseMetricAdjuster(double minimum) implements RightOfUseMetricAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RightOfUseMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
