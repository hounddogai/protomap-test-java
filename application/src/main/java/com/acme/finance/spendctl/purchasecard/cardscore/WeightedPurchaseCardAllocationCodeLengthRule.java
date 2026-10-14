package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.ArrayList;
import java.util.List;

public record WeightedPurchaseCardAllocationCodeLengthRule(
        int maxLength) implements WeightedPurchaseCardAllocationRule {
    @Override
    public List<String> check(WeightedPurchaseCardAllocation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
