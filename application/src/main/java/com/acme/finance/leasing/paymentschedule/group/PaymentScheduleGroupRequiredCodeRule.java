package com.acme.finance.leasing.paymentschedule.group;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleGroupRequiredCodeRule(String message) implements PaymentScheduleGroupRule {
    @Override
    public List<String> check(PaymentScheduleGroup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
