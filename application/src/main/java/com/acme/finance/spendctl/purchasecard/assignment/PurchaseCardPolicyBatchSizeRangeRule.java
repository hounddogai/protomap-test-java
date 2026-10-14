package com.acme.finance.spendctl.purchasecard.assignment;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardPolicyBatchSizeRangeRule(int min, int max) implements PurchaseCardPolicyRule {
    @Override
    public List<String> check(PurchaseCardPolicy item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
