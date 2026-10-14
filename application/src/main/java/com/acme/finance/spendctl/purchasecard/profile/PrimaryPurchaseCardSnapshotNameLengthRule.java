package com.acme.finance.spendctl.purchasecard.profile;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPurchaseCardSnapshotNameLengthRule(int maxLength) implements PrimaryPurchaseCardSnapshotRule {
    @Override
    public List<String> check(PrimaryPurchaseCardSnapshot item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
