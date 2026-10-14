package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleBaselineRequiredNameRule(String message) implements PaymentScheduleBaselineRule {
    @Override
    public List<String> check(PaymentScheduleBaseline item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
