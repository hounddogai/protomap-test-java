package com.acme.finance.investor.capitalcall.milestone;

public record PercentCapitalCallMilestoneAdjuster(double percent) implements CapitalCallMilestoneFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CapitalCallMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
