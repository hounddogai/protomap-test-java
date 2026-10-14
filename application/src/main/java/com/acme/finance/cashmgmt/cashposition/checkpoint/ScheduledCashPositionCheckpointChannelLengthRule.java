package com.acme.finance.cashmgmt.cashposition.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCashPositionCheckpointChannelLengthRule(
        int maxLength) implements ScheduledCashPositionCheckpointRule {
    @Override
    public List<String> check(ScheduledCashPositionCheckpoint item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
