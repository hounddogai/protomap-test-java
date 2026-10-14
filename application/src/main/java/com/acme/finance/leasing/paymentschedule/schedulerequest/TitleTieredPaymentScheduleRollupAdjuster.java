package com.acme.finance.leasing.paymentschedule.schedulerequest;

import java.util.Map;

public record TitleTieredPaymentScheduleRollupAdjuster(
        Map<String, Double> factors) implements TieredPaymentScheduleRollupAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(TieredPaymentScheduleRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
