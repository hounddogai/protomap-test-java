package com.acme.finance.leasing.paymentschedule.score;

public record MinimumPaymentScheduleReservationAdjuster(double minimum) implements PaymentScheduleReservationStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PaymentScheduleReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
