package com.acme.finance.leasing.paymentschedule.baseline;

public record CapWeightedPaymentScheduleCheckpointAdjuster(
        double cap) implements WeightedPaymentScheduleCheckpointModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedPaymentScheduleCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
