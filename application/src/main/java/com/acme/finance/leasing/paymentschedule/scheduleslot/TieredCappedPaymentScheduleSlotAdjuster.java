package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.List;

public record TieredCappedPaymentScheduleSlotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CappedPaymentScheduleSlotAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CappedPaymentScheduleSlot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
