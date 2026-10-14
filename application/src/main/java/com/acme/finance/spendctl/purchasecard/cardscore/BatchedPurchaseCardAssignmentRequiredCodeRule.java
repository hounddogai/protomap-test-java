package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.ArrayList;
import java.util.List;

public record BatchedPurchaseCardAssignmentRequiredCodeRule(
        String message) implements BatchedPurchaseCardAssignmentRule {
    @Override
    public List<String> check(BatchedPurchaseCardAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
