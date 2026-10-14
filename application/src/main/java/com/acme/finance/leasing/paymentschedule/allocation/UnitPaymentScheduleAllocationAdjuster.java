package com.acme.finance.leasing.paymentschedule.allocation;

import java.util.Map;

public record UnitPaymentScheduleAllocationAdjuster(
        Map<String, Double> factors) implements PaymentScheduleAllocationAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(PaymentScheduleAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
