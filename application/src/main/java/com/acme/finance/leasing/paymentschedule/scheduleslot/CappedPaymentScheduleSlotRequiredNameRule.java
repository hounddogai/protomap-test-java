package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.ArrayList;
import java.util.List;

public record CappedPaymentScheduleSlotRequiredNameRule(String message) implements CappedPaymentScheduleSlotRule {
    @Override
    public List<String> check(CappedPaymentScheduleSlot item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
