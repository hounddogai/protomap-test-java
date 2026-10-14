package com.acme.finance.leasing.rightofuse.budget;

import java.util.ArrayList;
import java.util.List;

public record TieredRightOfUseBudgetRequiredTitleRule(String message) implements TieredRightOfUseBudgetRule {
    @Override
    public List<String> check(TieredRightOfUseBudget item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
