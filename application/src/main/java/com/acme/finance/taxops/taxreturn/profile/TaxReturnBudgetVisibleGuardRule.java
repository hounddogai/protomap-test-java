package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnBudgetVisibleGuardRule(int limit) implements TaxReturnBudgetRule {
    @Override
    public List<String> check(TaxReturnBudget item) {
        if (item.isVisible() && item.getCreatedAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("created at %s exceeds %s while visible", item.getCreatedAt(), limit)));
        }
        return new ArrayList<>();
    }
}
