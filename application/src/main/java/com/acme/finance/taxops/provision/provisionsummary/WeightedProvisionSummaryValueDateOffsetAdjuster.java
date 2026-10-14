package com.acme.finance.taxops.provision.provisionsummary;

public record WeightedProvisionSummaryValueDateOffsetAdjuster(double weight) implements WeightedProvisionSummaryFactor {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(WeightedProvisionSummary item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
