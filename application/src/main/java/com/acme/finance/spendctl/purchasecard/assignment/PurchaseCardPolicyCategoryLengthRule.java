package com.acme.finance.spendctl.purchasecard.assignment;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardPolicyCategoryLengthRule(int maxLength) implements PurchaseCardPolicyRule {
    @Override
    public List<String> check(PurchaseCardPolicy item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
