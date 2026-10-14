package com.acme.finance.leasing.paymentschedule.window;

import java.util.ArrayList;
import java.util.List;

public record GlobalPaymentScheduleScoreCodeLengthRule(int maxLength) implements GlobalPaymentScheduleScoreRule {
    @Override
    public List<String> check(GlobalPaymentScheduleScore item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
