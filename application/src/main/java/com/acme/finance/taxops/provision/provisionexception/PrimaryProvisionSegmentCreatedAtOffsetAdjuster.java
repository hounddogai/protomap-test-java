package com.acme.finance.taxops.provision.provisionexception;

public record PrimaryProvisionSegmentCreatedAtOffsetAdjuster(double weight) implements PrimaryProvisionSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(PrimaryProvisionSegment item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
