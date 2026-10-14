package com.acme.finance.leasing.paymentschedule.scheduleitem;

public record MinimumFallbackPaymentScheduleItemAdjuster(
        double minimum) implements FallbackPaymentScheduleItemAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackPaymentScheduleItem item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
