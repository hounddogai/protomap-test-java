package com.acme.finance.fpna.planversion.allocation;

import java.util.ArrayList;
import java.util.List;

public record ManualPlanVersionBudgetCodeLengthRule(int maxLength) implements ManualPlanVersionBudgetRule {
    @Override
    public List<String> check(ManualPlanVersionBudget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
