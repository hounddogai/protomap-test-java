package com.acme.finance.leasing.paymentschedule.rollup;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleReviewSourceLengthRule(int maxLength) implements PaymentScheduleReviewRule {
    @Override
    public List<String> check(PaymentScheduleReview item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
