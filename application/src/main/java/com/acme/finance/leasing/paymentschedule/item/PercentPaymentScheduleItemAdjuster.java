package com.acme.finance.leasing.paymentschedule.item;

public record PercentPaymentScheduleItemAdjuster(double percent) implements PaymentScheduleItemAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PaymentScheduleItem item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
