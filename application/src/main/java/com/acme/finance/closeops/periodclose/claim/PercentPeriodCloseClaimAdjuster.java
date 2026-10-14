package com.acme.finance.closeops.periodclose.claim;

public record PercentPeriodCloseClaimAdjuster(double percent) implements PeriodCloseClaimModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PeriodCloseClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
