package com.acme.finance.leasing.paymentschedule.rollup;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleReviewRequiredCodeRule(String message) implements PaymentScheduleReviewRule {
    @Override
    public List<String> check(PaymentScheduleReview item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
