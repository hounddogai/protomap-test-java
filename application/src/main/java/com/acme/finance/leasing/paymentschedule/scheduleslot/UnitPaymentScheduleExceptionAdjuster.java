package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.Map;

public record UnitPaymentScheduleExceptionAdjuster(
        Map<String, Double> factors) implements PaymentScheduleExceptionStep {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(PaymentScheduleException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
