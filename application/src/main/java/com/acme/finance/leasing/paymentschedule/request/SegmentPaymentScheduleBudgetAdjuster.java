package com.acme.finance.leasing.paymentschedule.request;

import java.util.Map;

public record SegmentPaymentScheduleBudgetAdjuster(
        Map<String, Double> factors) implements PaymentScheduleBudgetAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(PaymentScheduleBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
