package com.acme.finance.investor.capitalcall.callestimate;

public record PercentPendingCapitalCallEstimateAdjuster(double percent) implements PendingCapitalCallEstimateModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingCapitalCallEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
