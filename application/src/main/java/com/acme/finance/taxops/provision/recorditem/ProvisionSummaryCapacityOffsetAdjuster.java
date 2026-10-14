package com.acme.finance.taxops.provision.recorditem;

public record ProvisionSummaryCapacityOffsetAdjuster(double weight) implements ProvisionSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(ProvisionSummary item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
