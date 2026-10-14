package com.acme.finance.regreport.validation.template;

import java.util.ArrayList;
import java.util.List;

public record ValidationBudgetRequiredUnitRule(String message) implements ValidationBudgetRule {
    @Override
    public List<String> check(ValidationBudget item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
