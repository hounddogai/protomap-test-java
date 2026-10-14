package com.acme.finance.spendctl.purchasecard.policy;

import java.util.ArrayList;
import java.util.List;

public record PendingPurchaseCardPolicyCodeLengthRule(int maxLength) implements PendingPurchaseCardPolicyRule {
    @Override
    public List<String> check(PendingPurchaseCardPolicy item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
