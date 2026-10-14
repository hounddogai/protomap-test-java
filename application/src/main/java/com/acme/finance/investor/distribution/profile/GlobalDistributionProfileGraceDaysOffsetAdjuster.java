package com.acme.finance.investor.distribution.profile;

public record GlobalDistributionProfileGraceDaysOffsetAdjuster(double weight) implements GlobalDistributionProfileStep {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(GlobalDistributionProfile item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
