package com.acme.finance.leasing.paymentschedule.scheduleslot;

public record PercentRegionalPaymentSchedulePreferenceAdjuster(
        double percent) implements RegionalPaymentSchedulePreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalPaymentSchedulePreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
