package com.acme.finance.leasing.paymentschedule.window;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleMilestoneRequiredCodeRule(String message) implements PaymentScheduleMilestoneRule {
    @Override
    public List<String> check(PaymentScheduleMilestone item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
