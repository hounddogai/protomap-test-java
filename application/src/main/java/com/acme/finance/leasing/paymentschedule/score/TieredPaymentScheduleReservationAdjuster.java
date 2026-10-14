package com.acme.finance.leasing.paymentschedule.score;

import java.util.List;

public record TieredPaymentScheduleReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PaymentScheduleReservationStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PaymentScheduleReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
