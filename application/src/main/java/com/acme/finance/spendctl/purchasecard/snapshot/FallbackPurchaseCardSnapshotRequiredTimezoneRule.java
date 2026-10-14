package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.ArrayList;
import java.util.List;

public record FallbackPurchaseCardSnapshotRequiredTimezoneRule(
        String message) implements FallbackPurchaseCardSnapshotRule {
    @Override
    public List<String> check(FallbackPurchaseCardSnapshot item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
