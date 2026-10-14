package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleForecastTimezoneLengthRule(int maxLength) implements PaymentScheduleForecastRule {
    @Override
    public List<String> check(PaymentScheduleForecast item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
