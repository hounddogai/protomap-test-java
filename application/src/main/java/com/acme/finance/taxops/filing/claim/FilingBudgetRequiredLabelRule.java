package com.acme.finance.taxops.filing.claim;

import java.util.ArrayList;
import java.util.List;

public record FilingBudgetRequiredLabelRule(String message) implements FilingBudgetRule {
    @Override
    public List<String> check(FilingBudget item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
