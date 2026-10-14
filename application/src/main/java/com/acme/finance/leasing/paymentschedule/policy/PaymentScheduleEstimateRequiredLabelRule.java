package com.acme.finance.leasing.paymentschedule.policy;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleEstimateRequiredLabelRule(String message) implements PaymentScheduleEstimateRule {
    @Override
    public List<String> check(PaymentScheduleEstimate item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
