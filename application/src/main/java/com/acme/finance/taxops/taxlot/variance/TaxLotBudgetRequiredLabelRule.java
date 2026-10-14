package com.acme.finance.taxops.taxlot.variance;

import java.util.ArrayList;
import java.util.List;

public record TaxLotBudgetRequiredLabelRule(String message) implements TaxLotBudgetRule {
    @Override
    public List<String> check(TaxLotBudget item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
