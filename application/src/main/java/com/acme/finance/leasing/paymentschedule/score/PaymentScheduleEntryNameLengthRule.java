package com.acme.finance.leasing.paymentschedule.score;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleEntryNameLengthRule(int maxLength) implements PaymentScheduleEntryRule {
    @Override
    public List<String> check(PaymentScheduleEntry item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
