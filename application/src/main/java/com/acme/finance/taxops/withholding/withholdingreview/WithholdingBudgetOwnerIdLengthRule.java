package com.acme.finance.taxops.withholding.withholdingreview;

import java.util.ArrayList;
import java.util.List;

public record WithholdingBudgetOwnerIdLengthRule(int maxLength) implements WithholdingBudgetRule {
    @Override
    public List<String> check(WithholdingBudget item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
