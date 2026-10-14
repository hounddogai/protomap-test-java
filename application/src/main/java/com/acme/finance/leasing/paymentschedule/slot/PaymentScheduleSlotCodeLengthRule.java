package com.acme.finance.leasing.paymentschedule.slot;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleSlotCodeLengthRule(int maxLength) implements PaymentScheduleSlotRule {
    @Override
    public List<String> check(PaymentScheduleSlot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
