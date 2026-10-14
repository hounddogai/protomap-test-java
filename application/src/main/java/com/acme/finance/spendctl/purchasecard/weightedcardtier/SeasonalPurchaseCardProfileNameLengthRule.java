package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPurchaseCardProfileNameLengthRule(int maxLength) implements SeasonalPurchaseCardProfileRule {
    @Override
    public List<String> check(SeasonalPurchaseCardProfile item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
