package com.acme.finance.leasing.paymentschedule.group;

public record MinimumLegacyPaymentScheduleReservationAdjuster(
        double minimum) implements LegacyPaymentScheduleReservationStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyPaymentScheduleReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
