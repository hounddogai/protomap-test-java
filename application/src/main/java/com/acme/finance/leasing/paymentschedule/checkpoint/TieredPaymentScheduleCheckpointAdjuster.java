package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.List;

public record TieredPaymentScheduleCheckpointAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PaymentScheduleCheckpointModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PaymentScheduleCheckpoint item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
