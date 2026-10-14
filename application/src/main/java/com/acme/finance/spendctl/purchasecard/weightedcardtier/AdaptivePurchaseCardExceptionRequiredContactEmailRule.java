package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePurchaseCardExceptionRequiredContactEmailRule(
        String message) implements AdaptivePurchaseCardExceptionRule {
    @Override
    public List<String> check(AdaptivePurchaseCardException item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
