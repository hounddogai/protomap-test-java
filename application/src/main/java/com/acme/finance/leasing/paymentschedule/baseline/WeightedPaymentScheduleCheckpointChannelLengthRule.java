package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.ArrayList;
import java.util.List;

public record WeightedPaymentScheduleCheckpointChannelLengthRule(
        int maxLength) implements WeightedPaymentScheduleCheckpointRule {
    @Override
    public List<String> check(WeightedPaymentScheduleCheckpoint item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
