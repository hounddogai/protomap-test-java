package com.acme.finance.regreport.filing.metric;

import java.util.ArrayList;
import java.util.List;

public record FilingBudgetCodeLengthRule(int maxLength) implements FilingBudgetRule {
    @Override
    public List<String> check(FilingBudget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
