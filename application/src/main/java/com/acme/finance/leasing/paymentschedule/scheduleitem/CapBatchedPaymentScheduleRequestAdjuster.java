package com.acme.finance.leasing.paymentschedule.scheduleitem;

public record CapBatchedPaymentScheduleRequestAdjuster(double cap) implements BatchedPaymentScheduleRequestModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedPaymentScheduleRequest item, double value) {
        return Math.min(value, cap);
    }
}
