package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleCheckpointTitleLengthRule(int maxLength) implements PaymentScheduleCheckpointRule {
    @Override
    public List<String> check(PaymentScheduleCheckpoint item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
