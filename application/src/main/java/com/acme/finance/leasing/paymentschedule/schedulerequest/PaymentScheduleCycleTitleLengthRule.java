package com.acme.finance.leasing.paymentschedule.schedulerequest;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleCycleTitleLengthRule(int maxLength) implements PaymentScheduleCycleRule {
    @Override
    public List<String> check(PaymentScheduleCycle item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
