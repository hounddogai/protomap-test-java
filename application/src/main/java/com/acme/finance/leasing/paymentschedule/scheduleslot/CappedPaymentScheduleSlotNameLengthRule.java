package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.ArrayList;
import java.util.List;

public record CappedPaymentScheduleSlotNameLengthRule(int maxLength) implements CappedPaymentScheduleSlotRule {
    @Override
    public List<String> check(CappedPaymentScheduleSlot item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
