package com.acme.finance.leasing.paymentschedule.scheduleitem;

import java.util.ArrayList;
import java.util.List;

public record FallbackPaymentScheduleItemCountryLengthRule(int maxLength) implements FallbackPaymentScheduleItemRule {
    @Override
    public List<String> check(FallbackPaymentScheduleItem item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
