package com.acme.finance.leasing.paymentschedule.score;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPaymentScheduleReservationAdjuster(double step) implements PaymentScheduleReservationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PaymentScheduleReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
