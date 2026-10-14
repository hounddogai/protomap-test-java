package com.acme.finance.leasing.paymentschedule.schedulerequest;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleCycleWindowDaysRangeRule(int min, int max) implements PaymentScheduleCycleRule {
    @Override
    public List<String> check(PaymentScheduleCycle item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
