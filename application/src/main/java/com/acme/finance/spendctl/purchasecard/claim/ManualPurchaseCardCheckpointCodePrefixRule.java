package com.acme.finance.spendctl.purchasecard.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualPurchaseCardCheckpointCodePrefixRule(String prefix) implements ManualPurchaseCardCheckpointRule {
    @Override
    public List<String> check(ManualPurchaseCardCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
