package com.acme.finance.leasing.paymentschedule.allocation;

public record CapPaymentScheduleAllocationAdjuster(double cap) implements PaymentScheduleAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PaymentScheduleAllocation item, double value) {
        return Math.min(value, cap);
    }
}
