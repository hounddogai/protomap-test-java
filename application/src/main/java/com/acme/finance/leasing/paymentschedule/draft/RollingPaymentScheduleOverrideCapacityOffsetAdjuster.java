package com.acme.finance.leasing.paymentschedule.draft;

public record RollingPaymentScheduleOverrideCapacityOffsetAdjuster(
        double weight) implements RollingPaymentScheduleOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(RollingPaymentScheduleOverride item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
