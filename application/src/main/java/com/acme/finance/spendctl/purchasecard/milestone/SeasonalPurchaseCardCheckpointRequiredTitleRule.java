package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPurchaseCardCheckpointRequiredTitleRule(
        String message) implements SeasonalPurchaseCardCheckpointRule {
    @Override
    public List<String> check(SeasonalPurchaseCardCheckpoint item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
