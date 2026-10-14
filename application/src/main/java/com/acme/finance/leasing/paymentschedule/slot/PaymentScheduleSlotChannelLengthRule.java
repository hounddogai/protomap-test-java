package com.acme.finance.leasing.paymentschedule.slot;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleSlotChannelLengthRule(int maxLength) implements PaymentScheduleSlotRule {
    @Override
    public List<String> check(PaymentScheduleSlot item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
