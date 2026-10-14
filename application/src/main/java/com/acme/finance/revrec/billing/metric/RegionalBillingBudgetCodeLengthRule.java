package com.acme.finance.revrec.billing.metric;

import java.util.ArrayList;
import java.util.List;

public record RegionalBillingBudgetCodeLengthRule(int maxLength) implements RegionalBillingBudgetRule {
    @Override
    public List<String> check(RegionalBillingBudget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
