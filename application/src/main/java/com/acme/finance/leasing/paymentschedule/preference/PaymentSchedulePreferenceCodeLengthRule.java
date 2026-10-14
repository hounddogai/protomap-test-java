package com.acme.finance.leasing.paymentschedule.preference;

import java.util.ArrayList;
import java.util.List;

public record PaymentSchedulePreferenceCodeLengthRule(int maxLength) implements PaymentSchedulePreferenceRule {
    @Override
    public List<String> check(PaymentSchedulePreference item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
