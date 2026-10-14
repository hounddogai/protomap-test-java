package com.acme.finance.investor.distribution.review;

import java.util.ArrayList;
import java.util.List;

public record PendingDistributionOverrideNameLengthRule(int maxLength) implements PendingDistributionOverrideRule {
    @Override
    public List<String> check(PendingDistributionOverride item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
