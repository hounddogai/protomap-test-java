package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardWindowRevisionRangeRule(int min, int max) implements PurchaseCardWindowRule {
    @Override
    public List<String> check(PurchaseCardWindow item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
