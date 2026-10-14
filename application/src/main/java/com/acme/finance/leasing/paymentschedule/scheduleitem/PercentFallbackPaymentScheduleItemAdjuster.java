package com.acme.finance.leasing.paymentschedule.scheduleitem;

public record PercentFallbackPaymentScheduleItemAdjuster(
        double percent) implements FallbackPaymentScheduleItemAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackPaymentScheduleItem item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
