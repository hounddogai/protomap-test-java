package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.ArrayList;
import java.util.List;

public record WeightedPaymentScheduleCheckpointContactEmailLengthRule(
        int maxLength) implements WeightedPaymentScheduleCheckpointRule {
    @Override
    public List<String> check(WeightedPaymentScheduleCheckpoint item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
