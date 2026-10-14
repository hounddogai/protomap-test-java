package com.acme.finance.leasing.paymentschedule.policy;

import java.util.ArrayList;
import java.util.List;

public record PaymentSchedulePolicySourceLengthRule(int maxLength) implements PaymentSchedulePolicyRule {
    @Override
    public List<String> check(PaymentSchedulePolicy item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
