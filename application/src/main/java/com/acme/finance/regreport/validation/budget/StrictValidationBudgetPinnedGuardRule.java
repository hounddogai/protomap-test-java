package com.acme.finance.regreport.validation.budget;

import java.util.ArrayList;
import java.util.List;

public record StrictValidationBudgetPinnedGuardRule(int limit) implements StrictValidationBudgetRule {
    @Override
    public List<String> check(StrictValidationBudget item) {
        if (item.isPinned() && item.getLimit() > limit) {
            return new ArrayList<>(List.of(String.format("limit %s exceeds %s while pinned", item.getLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
