package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleExceptionRequiredChannelRule(String message) implements PaymentScheduleExceptionRule {
    @Override
    public List<String> check(PaymentScheduleException item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
