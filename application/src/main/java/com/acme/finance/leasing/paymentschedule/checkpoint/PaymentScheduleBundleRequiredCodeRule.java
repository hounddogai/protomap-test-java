package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleBundleRequiredCodeRule(String message) implements PaymentScheduleBundleRule {
    @Override
    public List<String> check(PaymentScheduleBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
