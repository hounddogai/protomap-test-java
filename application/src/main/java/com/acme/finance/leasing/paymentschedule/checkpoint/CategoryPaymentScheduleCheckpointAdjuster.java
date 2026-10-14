package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.Map;

public record CategoryPaymentScheduleCheckpointAdjuster(
        Map<String, Double> factors) implements PaymentScheduleCheckpointModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(PaymentScheduleCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
