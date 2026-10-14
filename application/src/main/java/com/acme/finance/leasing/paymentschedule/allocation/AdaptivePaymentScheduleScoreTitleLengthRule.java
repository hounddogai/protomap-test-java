package com.acme.finance.leasing.paymentschedule.allocation;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePaymentScheduleScoreTitleLengthRule(int maxLength) implements AdaptivePaymentScheduleScoreRule {
    @Override
    public List<String> check(AdaptivePaymentScheduleScore item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
