package com.acme.finance.leasing.paymentschedule.schedulerequest;

import java.util.List;

public record TieredTieredPaymentScheduleRollupAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TieredPaymentScheduleRollupAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TieredPaymentScheduleRollup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
