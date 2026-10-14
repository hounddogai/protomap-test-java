package com.acme.finance.leasing.paymentschedule.scheduleslot;

public record PercentCappedPaymentScheduleSlotAdjuster(double percent) implements CappedPaymentScheduleSlotAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedPaymentScheduleSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
