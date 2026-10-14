package com.acme.finance.spendctl.purchasecard.profile;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPurchaseCardSnapshotCodeLengthRule(int maxLength) implements PrimaryPurchaseCardSnapshotRule {
    @Override
    public List<String> check(PrimaryPurchaseCardSnapshot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
