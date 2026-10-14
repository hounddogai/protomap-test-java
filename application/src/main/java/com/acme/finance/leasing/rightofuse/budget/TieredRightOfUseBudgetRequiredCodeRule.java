package com.acme.finance.leasing.rightofuse.budget;

import java.util.ArrayList;
import java.util.List;

public record TieredRightOfUseBudgetRequiredCodeRule(String message) implements TieredRightOfUseBudgetRule {
    @Override
    public List<String> check(TieredRightOfUseBudget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
