package com.acme.finance.leasing.paymentschedule.checkpoint;

public record CapWeightedPaymentScheduleOverrideAdjuster(
        double cap) implements WeightedPaymentScheduleOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedPaymentScheduleOverride item, double value) {
        return Math.min(value, cap);
    }
}
