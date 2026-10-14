package com.acme.finance.investor.distribution.assignment;

public record PercentDistributionTemplateAdjuster(double percent) implements DistributionTemplateModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DistributionTemplate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
