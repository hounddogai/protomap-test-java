package com.acme.finance.leasing.paymentschedule.group;

public record PercentLegacyPaymentScheduleReservationAdjuster(
        double percent) implements LegacyPaymentScheduleReservationStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyPaymentScheduleReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
