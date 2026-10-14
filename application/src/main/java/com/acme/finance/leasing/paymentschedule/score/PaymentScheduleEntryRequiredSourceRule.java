package com.acme.finance.leasing.paymentschedule.score;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleEntryRequiredSourceRule(String message) implements PaymentScheduleEntryRule {
    @Override
    public List<String> check(PaymentScheduleEntry item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
