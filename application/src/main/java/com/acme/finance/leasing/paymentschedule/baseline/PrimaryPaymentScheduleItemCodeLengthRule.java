package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPaymentScheduleItemCodeLengthRule(int maxLength) implements PrimaryPaymentScheduleItemRule {
    @Override
    public List<String> check(PrimaryPaymentScheduleItem item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
