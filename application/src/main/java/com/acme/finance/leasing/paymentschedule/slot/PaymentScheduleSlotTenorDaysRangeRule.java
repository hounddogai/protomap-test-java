package com.acme.finance.leasing.paymentschedule.slot;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleSlotTenorDaysRangeRule(int min, int max) implements PaymentScheduleSlotRule {
    @Override
    public List<String> check(PaymentScheduleSlot item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
