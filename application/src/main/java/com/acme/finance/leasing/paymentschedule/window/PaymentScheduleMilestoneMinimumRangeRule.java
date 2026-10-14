package com.acme.finance.leasing.paymentschedule.window;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleMilestoneMinimumRangeRule(double min, double max) implements PaymentScheduleMilestoneRule {
    @Override
    public List<String> check(PaymentScheduleMilestone item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
