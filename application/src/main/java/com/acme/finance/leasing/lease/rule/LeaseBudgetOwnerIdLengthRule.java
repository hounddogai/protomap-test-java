package com.acme.finance.leasing.lease.rule;

import java.util.ArrayList;
import java.util.List;

public record LeaseBudgetOwnerIdLengthRule(int maxLength) implements LeaseBudgetRule {
    @Override
    public List<String> check(LeaseBudget item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
