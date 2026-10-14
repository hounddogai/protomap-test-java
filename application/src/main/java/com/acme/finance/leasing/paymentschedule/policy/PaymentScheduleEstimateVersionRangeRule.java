package com.acme.finance.leasing.paymentschedule.policy;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleEstimateVersionRangeRule(int min, int max) implements PaymentScheduleEstimateRule {
    @Override
    public List<String> check(PaymentScheduleEstimate item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
