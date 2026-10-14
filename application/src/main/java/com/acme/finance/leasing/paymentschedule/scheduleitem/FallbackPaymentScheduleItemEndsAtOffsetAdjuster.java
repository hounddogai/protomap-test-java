package com.acme.finance.leasing.paymentschedule.scheduleitem;

public record FallbackPaymentScheduleItemEndsAtOffsetAdjuster(
        double weight) implements FallbackPaymentScheduleItemAdjuster {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(FallbackPaymentScheduleItem item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
