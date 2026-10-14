package com.acme.finance.leasing.renewal.summary;

public record BatchedRenewalSchedulePriorityOffsetAdjuster(double weight) implements BatchedRenewalScheduleModifier {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(BatchedRenewalSchedule item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
