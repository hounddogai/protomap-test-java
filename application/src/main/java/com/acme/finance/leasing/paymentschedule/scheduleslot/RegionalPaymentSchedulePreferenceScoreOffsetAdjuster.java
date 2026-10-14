package com.acme.finance.leasing.paymentschedule.scheduleslot;

public record RegionalPaymentSchedulePreferenceScoreOffsetAdjuster(
        double weight) implements RegionalPaymentSchedulePreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(RegionalPaymentSchedulePreference item, double value) {
        return value + item.getScore() * weight;
    }
}
