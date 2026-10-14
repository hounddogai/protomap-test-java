package com.acme.finance.leasing.paymentschedule.scheduleslot;

public record PercentPaymentScheduleExceptionAdjuster(double percent) implements PaymentScheduleExceptionStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PaymentScheduleException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
