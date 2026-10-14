package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.Map;

public record CategoryPaymentScheduleBatchAdjuster(
        Map<String, Double> factors) implements PaymentScheduleBatchModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(PaymentScheduleBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
