package com.acme.finance.leasing.paymentschedule.item;

import java.util.Map;

public record CategoryPaymentScheduleItemAdjuster(Map<String, Double> factors) implements PaymentScheduleItemAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(PaymentScheduleItem item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
