package com.acme.finance.leasing.paymentschedule.schedulerequest;

import java.util.ArrayList;
import java.util.List;

public record PendingPaymentScheduleRequestCounterpartyLengthRule(
        int maxLength) implements PendingPaymentScheduleRequestRule {
    @Override
    public List<String> check(PendingPaymentScheduleRequest item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
