package com.acme.finance.investor.capitalcall.primarycallestimate;

public record RollingCapitalCallEstimateCeilingOffsetAdjuster(double weight) implements RollingCapitalCallEstimateStep {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(RollingCapitalCallEstimate item, double value) {
        return value + item.getCeiling() * weight;
    }
}
