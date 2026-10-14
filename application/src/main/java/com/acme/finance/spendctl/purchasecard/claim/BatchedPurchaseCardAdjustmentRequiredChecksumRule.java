package com.acme.finance.spendctl.purchasecard.claim;

import java.util.ArrayList;
import java.util.List;

public record BatchedPurchaseCardAdjustmentRequiredChecksumRule(
        String message) implements BatchedPurchaseCardAdjustmentRule {
    @Override
    public List<String> check(BatchedPurchaseCardAdjustment item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
