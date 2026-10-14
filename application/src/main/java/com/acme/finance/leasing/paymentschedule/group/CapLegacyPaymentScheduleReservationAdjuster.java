package com.acme.finance.leasing.paymentschedule.group;

public record CapLegacyPaymentScheduleReservationAdjuster(double cap) implements LegacyPaymentScheduleReservationStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyPaymentScheduleReservation item, double value) {
        return Math.min(value, cap);
    }
}
