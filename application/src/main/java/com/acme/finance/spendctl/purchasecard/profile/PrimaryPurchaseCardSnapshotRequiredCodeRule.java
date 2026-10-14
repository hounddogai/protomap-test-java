package com.acme.finance.spendctl.purchasecard.profile;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPurchaseCardSnapshotRequiredCodeRule(String message) implements PrimaryPurchaseCardSnapshotRule {
    @Override
    public List<String> check(PrimaryPurchaseCardSnapshot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
