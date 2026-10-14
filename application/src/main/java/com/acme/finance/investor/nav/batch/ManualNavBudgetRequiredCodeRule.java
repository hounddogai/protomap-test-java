package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.List;

public record ManualNavBudgetRequiredCodeRule(String message) implements ManualNavBudgetRule {
    @Override
    public List<String> check(ManualNavBudget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
