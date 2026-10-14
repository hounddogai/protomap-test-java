package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleOverrideCountryLengthRule(int maxLength) implements PaymentScheduleOverrideRule {
    @Override
    public List<String> check(PaymentScheduleOverride item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
