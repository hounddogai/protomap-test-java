package com.acme.finance.fpna.variance.recorditem;

import java.util.ArrayList;
import java.util.List;

public record VarianceBudgetRequiredCodeRule(String message) implements VarianceBudgetRule {
    @Override
    public List<String> check(VarianceBudget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
