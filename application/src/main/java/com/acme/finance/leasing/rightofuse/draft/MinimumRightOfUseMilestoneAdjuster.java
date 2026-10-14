package com.acme.finance.leasing.rightofuse.draft;

public record MinimumRightOfUseMilestoneAdjuster(double minimum) implements RightOfUseMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RightOfUseMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
