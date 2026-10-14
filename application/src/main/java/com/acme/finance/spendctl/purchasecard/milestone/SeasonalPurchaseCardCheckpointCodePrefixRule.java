package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalPurchaseCardCheckpointCodePrefixRule(
        String prefix) implements SeasonalPurchaseCardCheckpointRule {
    @Override
    public List<String> check(SeasonalPurchaseCardCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
