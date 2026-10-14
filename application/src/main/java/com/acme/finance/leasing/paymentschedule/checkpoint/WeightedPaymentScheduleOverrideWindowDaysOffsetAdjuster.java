package com.acme.finance.leasing.paymentschedule.checkpoint;

public record WeightedPaymentScheduleOverrideWindowDaysOffsetAdjuster(
        double weight) implements WeightedPaymentScheduleOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(WeightedPaymentScheduleOverride item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
