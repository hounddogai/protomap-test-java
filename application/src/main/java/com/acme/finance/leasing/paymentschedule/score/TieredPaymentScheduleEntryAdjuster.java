package com.acme.finance.leasing.paymentschedule.score;

import java.util.List;

public record TieredPaymentScheduleEntryAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PaymentScheduleEntryAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PaymentScheduleEntry item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
