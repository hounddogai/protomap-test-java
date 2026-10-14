package com.acme.finance.spendctl.purchasecard.cardtier;

import java.util.ArrayList;
import java.util.List;

public record FallbackPurchaseCardTierUpdatedAtRangeRule(int min, int max) implements FallbackPurchaseCardTierRule {
    @Override
    public List<String> check(FallbackPurchaseCardTier item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
