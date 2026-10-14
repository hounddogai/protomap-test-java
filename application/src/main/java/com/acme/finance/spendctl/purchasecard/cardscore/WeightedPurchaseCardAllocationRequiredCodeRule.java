package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.ArrayList;
import java.util.List;

public record WeightedPurchaseCardAllocationRequiredCodeRule(
        String message) implements WeightedPurchaseCardAllocationRule {
    @Override
    public List<String> check(WeightedPurchaseCardAllocation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
