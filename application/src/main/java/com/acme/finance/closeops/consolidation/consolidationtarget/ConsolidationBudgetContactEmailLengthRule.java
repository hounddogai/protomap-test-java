package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationBudgetContactEmailLengthRule(int maxLength) implements ConsolidationBudgetRule {
    @Override
    public List<String> check(ConsolidationBudget item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
