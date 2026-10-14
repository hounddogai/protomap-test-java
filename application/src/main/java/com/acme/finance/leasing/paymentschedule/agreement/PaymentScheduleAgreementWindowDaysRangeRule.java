package com.acme.finance.leasing.paymentschedule.agreement;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleAgreementWindowDaysRangeRule(int min, int max) implements PaymentScheduleAgreementRule {
    @Override
    public List<String> check(PaymentScheduleAgreement item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
