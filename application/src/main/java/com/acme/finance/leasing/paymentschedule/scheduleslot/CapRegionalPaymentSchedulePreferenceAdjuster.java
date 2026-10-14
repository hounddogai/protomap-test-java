package com.acme.finance.leasing.paymentschedule.scheduleslot;

public record CapRegionalPaymentSchedulePreferenceAdjuster(
        double cap) implements RegionalPaymentSchedulePreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalPaymentSchedulePreference item, double value) {
        return Math.min(value, cap);
    }
}
