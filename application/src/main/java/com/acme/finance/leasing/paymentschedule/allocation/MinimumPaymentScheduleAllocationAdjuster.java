package com.acme.finance.leasing.paymentschedule.allocation;

public record MinimumPaymentScheduleAllocationAdjuster(double minimum) implements PaymentScheduleAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PaymentScheduleAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
