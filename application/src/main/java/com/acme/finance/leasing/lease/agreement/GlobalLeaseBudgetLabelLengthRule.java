package com.acme.finance.leasing.lease.agreement;

import java.util.ArrayList;
import java.util.List;

public record GlobalLeaseBudgetLabelLengthRule(int maxLength) implements GlobalLeaseBudgetRule {
    @Override
    public List<String> check(GlobalLeaseBudget item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
