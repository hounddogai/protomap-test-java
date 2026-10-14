package com.acme.finance.revrec.deferral.assignment;

public record PercentScheduledDeferralAssignmentAdjuster(double percent) implements ScheduledDeferralAssignmentStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledDeferralAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
