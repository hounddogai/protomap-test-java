package com.acme.finance.leasing.paymentschedule.window;

import java.util.Map;

public record LabelPaymentScheduleMilestoneAdjuster(
        Map<String, Double> factors) implements PaymentScheduleMilestoneFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PaymentScheduleMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
