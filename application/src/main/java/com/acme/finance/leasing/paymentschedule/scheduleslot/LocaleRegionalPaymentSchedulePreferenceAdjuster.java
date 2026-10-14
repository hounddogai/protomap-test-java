package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.Map;

public record LocaleRegionalPaymentSchedulePreferenceAdjuster(
        Map<String, Double> factors) implements RegionalPaymentSchedulePreferenceAdjuster {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(RegionalPaymentSchedulePreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
