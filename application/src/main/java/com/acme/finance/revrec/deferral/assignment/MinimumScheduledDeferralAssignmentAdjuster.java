package com.acme.finance.revrec.deferral.assignment;

public record MinimumScheduledDeferralAssignmentAdjuster(double minimum) implements ScheduledDeferralAssignmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledDeferralAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
