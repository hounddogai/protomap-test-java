package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnBudgetRequiredEntityCodeRule(String message) implements TaxReturnBudgetRule {
    @Override
    public List<String> check(TaxReturnBudget item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
