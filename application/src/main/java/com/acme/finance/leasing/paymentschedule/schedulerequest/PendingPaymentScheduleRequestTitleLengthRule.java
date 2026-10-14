package com.acme.finance.leasing.paymentschedule.schedulerequest;

import java.util.ArrayList;
import java.util.List;

public record PendingPaymentScheduleRequestTitleLengthRule(int maxLength) implements PendingPaymentScheduleRequestRule {
    @Override
    public List<String> check(PendingPaymentScheduleRequest item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
