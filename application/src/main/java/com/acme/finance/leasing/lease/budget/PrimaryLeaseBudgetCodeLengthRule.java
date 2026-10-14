package com.acme.finance.leasing.lease.budget;

import java.util.ArrayList;
import java.util.List;

public record PrimaryLeaseBudgetCodeLengthRule(int maxLength) implements PrimaryLeaseBudgetRule {
    @Override
    public List<String> check(PrimaryLeaseBudget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
