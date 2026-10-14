package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.ArrayList;
import java.util.List;

public record BatchedPurchaseCardAssignmentCodeLengthRule(int maxLength) implements BatchedPurchaseCardAssignmentRule {
    @Override
    public List<String> check(BatchedPurchaseCardAssignment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
