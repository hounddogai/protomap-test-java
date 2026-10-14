package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationBudgetRequiredCostCenterRule(String message) implements ConsolidationBudgetRule {
    @Override
    public List<String> check(ConsolidationBudget item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
