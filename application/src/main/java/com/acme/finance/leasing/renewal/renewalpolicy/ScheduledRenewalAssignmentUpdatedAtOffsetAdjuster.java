package com.acme.finance.leasing.renewal.renewalpolicy;

public record ScheduledRenewalAssignmentUpdatedAtOffsetAdjuster(
        double weight) implements ScheduledRenewalAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(ScheduledRenewalAssignment item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
