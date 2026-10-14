package com.acme.finance.leasing.paymentschedule.score;

public record PercentPaymentScheduleEntryAdjuster(double percent) implements PaymentScheduleEntryAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PaymentScheduleEntry item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
