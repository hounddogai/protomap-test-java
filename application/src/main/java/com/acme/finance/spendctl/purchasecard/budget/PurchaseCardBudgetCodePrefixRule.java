package com.acme.finance.spendctl.purchasecard.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PurchaseCardBudgetCodePrefixRule(String prefix) implements PurchaseCardBudgetRule {
    @Override
    public List<String> check(PurchaseCardBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
