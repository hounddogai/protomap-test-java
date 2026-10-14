package com.acme.finance.revrec.billing.snapshot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledBillingCheckpointLimitRangeRule(int min, int max) implements ScheduledBillingCheckpointRule {
    @Override
    public List<String> check(ScheduledBillingCheckpoint item) {
        int value = item.getLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
