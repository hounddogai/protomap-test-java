package com.acme.finance.regreport.filing.metric;

import java.util.ArrayList;
import java.util.List;

public record FilingBudgetRequiredCodeRule(String message) implements FilingBudgetRule {
    @Override
    public List<String> check(FilingBudget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
