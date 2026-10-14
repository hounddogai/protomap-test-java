package com.acme.finance.investor.distribution.review;

import java.util.ArrayList;
import java.util.List;

public record PendingDistributionOverrideCodeLengthRule(int maxLength) implements PendingDistributionOverrideRule {
    @Override
    public List<String> check(PendingDistributionOverride item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
