package com.acme.finance.leasing.paymentschedule.allocation;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleAllocationCodeLengthRule(int maxLength) implements PaymentScheduleAllocationRule {
    @Override
    public List<String> check(PaymentScheduleAllocation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
