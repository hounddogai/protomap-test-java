package com.acme.finance.credit.exposure.allocation;

import java.util.ArrayList;
import java.util.List;

public record ExposureBudgetRequiredNameRule(String message) implements ExposureBudgetRule {
    @Override
    public List<String> check(ExposureBudget item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
