package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardWindowPriorityRangeRule(int min, int max) implements PurchaseCardWindowRule {
    @Override
    public List<String> check(PurchaseCardWindow item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
