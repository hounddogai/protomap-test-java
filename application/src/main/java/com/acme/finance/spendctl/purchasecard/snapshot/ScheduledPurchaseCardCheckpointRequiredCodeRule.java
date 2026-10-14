package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPurchaseCardCheckpointRequiredCodeRule(
        String message) implements ScheduledPurchaseCardCheckpointRule {
    @Override
    public List<String> check(ScheduledPurchaseCardCheckpoint item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
