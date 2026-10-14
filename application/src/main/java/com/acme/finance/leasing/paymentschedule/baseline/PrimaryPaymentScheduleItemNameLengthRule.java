package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPaymentScheduleItemNameLengthRule(int maxLength) implements PrimaryPaymentScheduleItemRule {
    @Override
    public List<String> check(PrimaryPaymentScheduleItem item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
