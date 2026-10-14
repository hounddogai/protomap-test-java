package com.acme.finance.leasing.paymentschedule.item;

import java.util.List;

public record TieredPaymentScheduleItemAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PaymentScheduleItemAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PaymentScheduleItem item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
