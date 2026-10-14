package com.acme.finance.leasing.rightofuse.usetier;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseBudgetRequiredTitleRule(String message) implements RightOfUseBudgetRule {
    @Override
    public List<String> check(RightOfUseBudget item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
