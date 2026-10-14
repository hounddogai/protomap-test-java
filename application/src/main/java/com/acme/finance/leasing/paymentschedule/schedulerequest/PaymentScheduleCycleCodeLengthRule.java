package com.acme.finance.leasing.paymentschedule.schedulerequest;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleCycleCodeLengthRule(int maxLength) implements PaymentScheduleCycleRule {
    @Override
    public List<String> check(PaymentScheduleCycle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
