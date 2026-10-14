package com.acme.finance.leasing.paymentschedule.checkpoint;

public record CapPaymentScheduleCheckpointAdjuster(double cap) implements PaymentScheduleCheckpointModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PaymentScheduleCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
