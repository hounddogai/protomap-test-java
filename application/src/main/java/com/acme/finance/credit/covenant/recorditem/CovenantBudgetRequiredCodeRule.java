package com.acme.finance.credit.covenant.recorditem;

import java.util.ArrayList;
import java.util.List;

public record CovenantBudgetRequiredCodeRule(String message) implements CovenantBudgetRule {
    @Override
    public List<String> check(CovenantBudget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
