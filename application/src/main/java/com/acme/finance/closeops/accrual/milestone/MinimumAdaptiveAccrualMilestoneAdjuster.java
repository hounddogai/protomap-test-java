package com.acme.finance.closeops.accrual.milestone;

public record MinimumAdaptiveAccrualMilestoneAdjuster(double minimum) implements AdaptiveAccrualMilestoneModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveAccrualMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
