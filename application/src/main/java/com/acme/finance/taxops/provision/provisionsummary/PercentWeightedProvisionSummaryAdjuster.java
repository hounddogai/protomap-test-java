package com.acme.finance.taxops.provision.provisionsummary;

public record PercentWeightedProvisionSummaryAdjuster(double percent) implements WeightedProvisionSummaryFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedProvisionSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
