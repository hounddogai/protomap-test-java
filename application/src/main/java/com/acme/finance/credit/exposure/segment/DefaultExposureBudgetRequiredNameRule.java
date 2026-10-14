package com.acme.finance.credit.exposure.segment;

import java.util.ArrayList;
import java.util.List;

public record DefaultExposureBudgetRequiredNameRule(String message) implements DefaultExposureBudgetRule {
    @Override
    public List<String> check(DefaultExposureBudget item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
