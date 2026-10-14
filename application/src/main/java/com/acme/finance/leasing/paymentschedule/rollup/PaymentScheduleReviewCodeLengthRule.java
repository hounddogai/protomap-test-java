package com.acme.finance.leasing.paymentschedule.rollup;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleReviewCodeLengthRule(int maxLength) implements PaymentScheduleReviewRule {
    @Override
    public List<String> check(PaymentScheduleReview item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
