package com.acme.finance.revrec.billing.snapshot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledBillingCheckpointSegmentLengthRule(int maxLength) implements ScheduledBillingCheckpointRule {
    @Override
    public List<String> check(ScheduledBillingCheckpoint item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
