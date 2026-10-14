package com.acme.finance.leasing.paymentschedule.group;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleGroupRequiredReviewerRule(String message) implements PaymentScheduleGroupRule {
    @Override
    public List<String> check(PaymentScheduleGroup item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
