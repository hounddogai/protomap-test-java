package com.acme.finance.leasing.paymentschedule.schedulerequest;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleCycleRequiredTitleRule(String message) implements PaymentScheduleCycleRule {
    @Override
    public List<String> check(PaymentScheduleCycle item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
