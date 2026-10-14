package com.acme.finance.taxops.taxlot.bundle;

import java.util.ArrayList;
import java.util.List;

public record FallbackTaxLotBudgetRequiredCodeRule(String message) implements FallbackTaxLotBudgetRule {
    @Override
    public List<String> check(FallbackTaxLotBudget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
