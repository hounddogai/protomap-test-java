package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.ArrayList;
import java.util.List;

public record BatchedPurchaseCardAssignmentContactEmailLengthRule(
        int maxLength) implements BatchedPurchaseCardAssignmentRule {
    @Override
    public List<String> check(BatchedPurchaseCardAssignment item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
