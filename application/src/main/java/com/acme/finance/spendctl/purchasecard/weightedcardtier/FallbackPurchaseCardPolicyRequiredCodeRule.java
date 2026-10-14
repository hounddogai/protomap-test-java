package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.ArrayList;
import java.util.List;

public record FallbackPurchaseCardPolicyRequiredCodeRule(String message) implements FallbackPurchaseCardPolicyRule {
    @Override
    public List<String> check(FallbackPurchaseCardPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
