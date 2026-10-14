package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPurchaseCardProfileRequiredCodeRule(String message) implements SeasonalPurchaseCardProfileRule {
    @Override
    public List<String> check(SeasonalPurchaseCardProfile item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
