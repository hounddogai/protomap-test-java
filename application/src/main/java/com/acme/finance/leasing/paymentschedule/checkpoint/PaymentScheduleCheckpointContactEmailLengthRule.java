package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleCheckpointContactEmailLengthRule(int maxLength) implements PaymentScheduleCheckpointRule {
    @Override
    public List<String> check(PaymentScheduleCheckpoint item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
