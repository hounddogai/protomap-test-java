package com.acme.finance.leasing.paymentschedule.slot;

import java.util.List;

public record TieredPaymentScheduleSlotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PaymentScheduleSlotModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PaymentScheduleSlot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
