package com.acme.finance.leasing.paymentschedule.scheduleitem;

import java.util.Map;

public record CountryFallbackPaymentScheduleItemAdjuster(
        Map<String, Double> factors) implements FallbackPaymentScheduleItemAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(FallbackPaymentScheduleItem item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
