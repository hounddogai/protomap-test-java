package com.acme.finance.taxops.withholding.bundle;

public record MinimumWithholdingMilestoneAdjuster(double minimum) implements WithholdingMilestoneStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WithholdingMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
