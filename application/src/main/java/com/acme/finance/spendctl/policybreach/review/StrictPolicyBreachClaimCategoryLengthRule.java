package com.acme.finance.spendctl.policybreach.review;

import java.util.ArrayList;
import java.util.List;

public record StrictPolicyBreachClaimCategoryLengthRule(int maxLength) implements StrictPolicyBreachClaimRule {
    @Override
    public List<String> check(StrictPolicyBreachClaim item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
