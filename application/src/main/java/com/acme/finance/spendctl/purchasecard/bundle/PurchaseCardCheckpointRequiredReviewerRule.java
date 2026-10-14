package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardCheckpointRequiredReviewerRule(String message) implements PurchaseCardCheckpointRule {
    @Override
    public List<String> check(PurchaseCardCheckpoint item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
