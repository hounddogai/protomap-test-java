package com.acme.finance.investor.capitalcall.callestimate;

public record CapPendingCapitalCallEstimateAdjuster(double cap) implements PendingCapitalCallEstimateModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingCapitalCallEstimate item, double value) {
        return Math.min(value, cap);
    }
}
