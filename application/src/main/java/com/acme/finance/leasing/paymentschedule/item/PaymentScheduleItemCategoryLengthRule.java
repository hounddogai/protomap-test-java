package com.acme.finance.leasing.paymentschedule.item;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleItemCategoryLengthRule(int maxLength) implements PaymentScheduleItemRule {
    @Override
    public List<String> check(PaymentScheduleItem item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
