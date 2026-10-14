package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationBudgetCostCenterLengthRule(int maxLength) implements ConsolidationBudgetRule {
    @Override
    public List<String> check(ConsolidationBudget item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
