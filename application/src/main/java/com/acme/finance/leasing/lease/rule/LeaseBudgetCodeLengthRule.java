package com.acme.finance.leasing.lease.rule;

import java.util.ArrayList;
import java.util.List;

public record LeaseBudgetCodeLengthRule(int maxLength) implements LeaseBudgetRule {
    @Override
    public List<String> check(LeaseBudget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
