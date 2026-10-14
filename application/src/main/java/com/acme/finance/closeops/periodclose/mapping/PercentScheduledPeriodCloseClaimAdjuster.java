package com.acme.finance.closeops.periodclose.mapping;

public record PercentScheduledPeriodCloseClaimAdjuster(double percent) implements ScheduledPeriodCloseClaimAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledPeriodCloseClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
