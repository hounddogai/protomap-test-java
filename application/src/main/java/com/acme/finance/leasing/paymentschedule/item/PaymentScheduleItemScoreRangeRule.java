package com.acme.finance.leasing.paymentschedule.item;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleItemScoreRangeRule(double min, double max) implements PaymentScheduleItemRule {
    @Override
    public List<String> check(PaymentScheduleItem item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
