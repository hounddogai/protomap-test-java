package com.acme.finance.taxops.provision.summary;

public record StrictProvisionSummaryThresholdOffsetAdjuster(double weight) implements StrictProvisionSummaryStep {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(StrictProvisionSummary item, double value) {
        return value + item.getThreshold() * weight;
    }
}
