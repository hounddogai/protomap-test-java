package com.acme.finance.leasing.paymentschedule.target;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleClaimTitleLengthRule(int maxLength) implements PaymentScheduleClaimRule {
    @Override
    public List<String> check(PaymentScheduleClaim item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
