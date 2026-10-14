package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.List;

public record TieredPaymentScheduleOverrideAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PaymentScheduleOverrideModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PaymentScheduleOverride item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
