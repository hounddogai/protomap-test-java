package com.acme.finance.leasing.paymentschedule.schedulerequest;

import java.util.ArrayList;
import java.util.List;

public record PendingPaymentScheduleRequestCodeLengthRule(int maxLength) implements PendingPaymentScheduleRequestRule {
    @Override
    public List<String> check(PendingPaymentScheduleRequest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
