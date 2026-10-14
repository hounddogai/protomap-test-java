package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record WeightedPaymentScheduleOverrideCodeLengthRule(
        int maxLength) implements WeightedPaymentScheduleOverrideRule {
    @Override
    public List<String> check(WeightedPaymentScheduleOverride item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
