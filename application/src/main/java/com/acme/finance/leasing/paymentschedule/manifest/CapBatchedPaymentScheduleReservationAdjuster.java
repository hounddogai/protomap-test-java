package com.acme.finance.leasing.paymentschedule.manifest;

public record CapBatchedPaymentScheduleReservationAdjuster(
        double cap) implements BatchedPaymentScheduleReservationAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedPaymentScheduleReservation item, double value) {
        return Math.min(value, cap);
    }
}
