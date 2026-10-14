package com.acme.finance.credit.exposure.allocation;

import java.util.ArrayList;
import java.util.List;

public record ExposureBudgetRequiredCodeRule(String message) implements ExposureBudgetRule {
    @Override
    public List<String> check(ExposureBudget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
