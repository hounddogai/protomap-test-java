package com.acme.finance.spendctl.purchasecard.claim;

import java.util.ArrayList;
import java.util.List;

public record BatchedPurchaseCardAdjustmentLabelLengthRule(int maxLength) implements BatchedPurchaseCardAdjustmentRule {
    @Override
    public List<String> check(BatchedPurchaseCardAdjustment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
