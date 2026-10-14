package com.acme.finance.leasing.paymentschedule.item;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleItemRequiredNameRule(String message) implements PaymentScheduleItemRule {
    @Override
    public List<String> check(PaymentScheduleItem item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
