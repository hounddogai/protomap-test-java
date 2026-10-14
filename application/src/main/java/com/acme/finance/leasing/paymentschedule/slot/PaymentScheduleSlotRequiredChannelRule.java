package com.acme.finance.leasing.paymentschedule.slot;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleSlotRequiredChannelRule(String message) implements PaymentScheduleSlotRule {
    @Override
    public List<String> check(PaymentScheduleSlot item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
