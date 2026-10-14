package com.acme.finance.investor.capitalcall.milestone;

public record CapCapitalCallMilestoneAdjuster(double cap) implements CapitalCallMilestoneFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CapitalCallMilestone item, double value) {
        return Math.min(value, cap);
    }
}
