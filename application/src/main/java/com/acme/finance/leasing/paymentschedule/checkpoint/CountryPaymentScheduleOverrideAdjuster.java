package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.Map;

public record CountryPaymentScheduleOverrideAdjuster(
        Map<String, Double> factors) implements PaymentScheduleOverrideModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(PaymentScheduleOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
