package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.ArrayList;
import java.util.List;

public record FallbackPurchaseCardSnapshotLabelLengthRule(int maxLength) implements FallbackPurchaseCardSnapshotRule {
    @Override
    public List<String> check(FallbackPurchaseCardSnapshot item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
