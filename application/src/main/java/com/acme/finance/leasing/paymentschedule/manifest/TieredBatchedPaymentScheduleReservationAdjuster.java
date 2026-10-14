package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.List;

public record TieredBatchedPaymentScheduleReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedPaymentScheduleReservationAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedPaymentScheduleReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
