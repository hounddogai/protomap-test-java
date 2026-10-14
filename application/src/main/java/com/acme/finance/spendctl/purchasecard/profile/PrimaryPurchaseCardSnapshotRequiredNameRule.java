package com.acme.finance.spendctl.purchasecard.profile;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPurchaseCardSnapshotRequiredNameRule(String message) implements PrimaryPurchaseCardSnapshotRule {
    @Override
    public List<String> check(PrimaryPurchaseCardSnapshot item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
