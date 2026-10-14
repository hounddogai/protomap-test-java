package com.acme.finance.leasing.paymentschedule.score;

public record PaymentScheduleReservationPrincipalOffsetAdjuster(
        double weight) implements PaymentScheduleReservationStep {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(PaymentScheduleReservation item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
