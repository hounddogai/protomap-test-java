package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPaymentScheduleItemCategoryLengthRule(int maxLength) implements PrimaryPaymentScheduleItemRule {
    @Override
    public List<String> check(PrimaryPaymentScheduleItem item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
