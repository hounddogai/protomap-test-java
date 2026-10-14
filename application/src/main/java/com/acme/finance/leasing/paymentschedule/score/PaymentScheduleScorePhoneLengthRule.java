package com.acme.finance.leasing.paymentschedule.score;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleScorePhoneLengthRule(int maxLength) implements PaymentScheduleScoreRule {
    @Override
    public List<String> check(PaymentScheduleScore item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
