package com.acme.finance.investor.capitalcall.primarycallestimate;

public record PercentRollingCapitalCallEstimateAdjuster(double percent) implements RollingCapitalCallEstimateStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingCapitalCallEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
