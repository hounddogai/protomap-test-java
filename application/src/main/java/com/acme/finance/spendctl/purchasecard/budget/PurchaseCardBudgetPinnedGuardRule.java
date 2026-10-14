package com.acme.finance.spendctl.purchasecard.budget;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardBudgetPinnedGuardRule(double limit) implements PurchaseCardBudgetRule {
    @Override
    public List<String> check(PurchaseCardBudget item) {
        if (item.isPinned() && item.getRate() > limit) {
            return new ArrayList<>(List.of(String.format("rate %s exceeds %s while pinned", item.getRate(), limit)));
        }
        return new ArrayList<>();
    }
}
