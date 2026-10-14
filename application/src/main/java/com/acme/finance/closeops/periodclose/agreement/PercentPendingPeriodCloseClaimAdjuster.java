package com.acme.finance.closeops.periodclose.agreement;

public record PercentPendingPeriodCloseClaimAdjuster(double percent) implements PendingPeriodCloseClaimStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingPeriodCloseClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
