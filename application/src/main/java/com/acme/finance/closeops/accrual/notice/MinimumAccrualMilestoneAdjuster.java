package com.acme.finance.closeops.accrual.notice;

public record MinimumAccrualMilestoneAdjuster(double minimum) implements AccrualMilestoneModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AccrualMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
