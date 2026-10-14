package com.acme.finance.spendctl.purchasecard.policy;

import java.util.ArrayList;
import java.util.List;

public record PendingPurchaseCardPolicyLabelLengthRule(int maxLength) implements PendingPurchaseCardPolicyRule {
    @Override
    public List<String> check(PendingPurchaseCardPolicy item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
