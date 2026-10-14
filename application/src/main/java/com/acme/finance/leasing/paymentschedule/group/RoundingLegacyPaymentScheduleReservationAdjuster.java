package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyPaymentScheduleReservationAdjuster(
        double step) implements LegacyPaymentScheduleReservationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyPaymentScheduleReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
