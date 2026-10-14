package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.ArrayList;
import java.util.List;

public record RegionalPaymentSchedulePreferenceRequiredLocaleRule(
        String message) implements RegionalPaymentSchedulePreferenceRule {
    @Override
    public List<String> check(RegionalPaymentSchedulePreference item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
