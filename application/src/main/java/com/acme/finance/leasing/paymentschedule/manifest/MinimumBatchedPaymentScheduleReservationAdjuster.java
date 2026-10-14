package com.acme.finance.leasing.paymentschedule.manifest;

public record MinimumBatchedPaymentScheduleReservationAdjuster(
        double minimum) implements BatchedPaymentScheduleReservationAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedPaymentScheduleReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
