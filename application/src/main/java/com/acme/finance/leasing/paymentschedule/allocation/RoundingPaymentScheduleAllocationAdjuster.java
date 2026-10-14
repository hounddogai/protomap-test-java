package com.acme.finance.leasing.paymentschedule.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPaymentScheduleAllocationAdjuster(double step) implements PaymentScheduleAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PaymentScheduleAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
