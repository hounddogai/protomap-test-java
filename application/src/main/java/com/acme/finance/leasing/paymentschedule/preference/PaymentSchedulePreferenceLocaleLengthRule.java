package com.acme.finance.leasing.paymentschedule.preference;

import java.util.ArrayList;
import java.util.List;

public record PaymentSchedulePreferenceLocaleLengthRule(int maxLength) implements PaymentSchedulePreferenceRule {
    @Override
    public List<String> check(PaymentSchedulePreference item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
