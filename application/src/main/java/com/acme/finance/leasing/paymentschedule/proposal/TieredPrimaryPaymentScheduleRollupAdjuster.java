package com.acme.finance.leasing.paymentschedule.proposal;

import java.util.List;

public record TieredPrimaryPaymentScheduleRollupAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryPaymentScheduleRollupAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryPaymentScheduleRollup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
