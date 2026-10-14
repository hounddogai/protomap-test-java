package com.acme.finance.leasing.renewal.summary;

public record CapBatchedRenewalScheduleAdjuster(double cap) implements BatchedRenewalScheduleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedRenewalSchedule item, double value) {
        return Math.min(value, cap);
    }
}
