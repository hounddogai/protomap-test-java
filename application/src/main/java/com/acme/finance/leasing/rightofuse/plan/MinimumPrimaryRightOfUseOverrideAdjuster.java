package com.acme.finance.leasing.rightofuse.plan;

public record MinimumPrimaryRightOfUseOverrideAdjuster(double minimum) implements PrimaryRightOfUseOverrideStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryRightOfUseOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
