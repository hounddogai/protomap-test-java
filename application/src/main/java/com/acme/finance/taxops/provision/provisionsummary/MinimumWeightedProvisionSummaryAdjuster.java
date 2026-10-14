package com.acme.finance.taxops.provision.provisionsummary;

public record MinimumWeightedProvisionSummaryAdjuster(double minimum) implements WeightedProvisionSummaryFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedProvisionSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
