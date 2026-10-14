package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPaymentScheduleItemRequiredNameRule(String message) implements PrimaryPaymentScheduleItemRule {
    @Override
    public List<String> check(PrimaryPaymentScheduleItem item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
