package com.acme.finance.leasing.paymentschedule.scheduleslot;

public record PaymentScheduleExceptionBookingDateOffsetAdjuster(double weight) implements PaymentScheduleExceptionStep {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(PaymentScheduleException item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
