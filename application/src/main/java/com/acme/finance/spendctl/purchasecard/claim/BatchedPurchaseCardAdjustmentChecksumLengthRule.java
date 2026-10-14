package com.acme.finance.spendctl.purchasecard.claim;

import java.util.ArrayList;
import java.util.List;

public record BatchedPurchaseCardAdjustmentChecksumLengthRule(
        int maxLength) implements BatchedPurchaseCardAdjustmentRule {
    @Override
    public List<String> check(BatchedPurchaseCardAdjustment item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
