package com.acme.finance.leasing.paymentschedule.scheduleslot;

public record PaymentSchedulePlanDurationMinutesOffsetAdjuster(double weight) implements PaymentSchedulePlanStep {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(PaymentSchedulePlan item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
