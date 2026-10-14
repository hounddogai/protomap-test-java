package com.acme.finance.spendctl.purchasecard.claim;

import java.util.ArrayList;
import java.util.List;

public record ManualPurchaseCardCheckpointRequiredTitleRule(
        String message) implements ManualPurchaseCardCheckpointRule {
    @Override
    public List<String> check(ManualPurchaseCardCheckpoint item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
