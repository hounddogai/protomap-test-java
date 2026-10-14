package com.acme.finance.leasing.paymentschedule.window;

import java.util.List;

public record TieredGlobalPaymentScheduleScoreAdjuster(
        List<Double> bounds,
        List<Double> rates) implements GlobalPaymentScheduleScoreFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(GlobalPaymentScheduleScore item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
