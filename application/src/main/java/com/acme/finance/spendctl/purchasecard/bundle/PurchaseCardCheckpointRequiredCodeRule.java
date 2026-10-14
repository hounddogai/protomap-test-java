package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardCheckpointRequiredCodeRule(String message) implements PurchaseCardCheckpointRule {
    @Override
    public List<String> check(PurchaseCardCheckpoint item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
