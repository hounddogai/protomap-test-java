package com.acme.finance.credit.creditline.slot;

import java.util.ArrayList;
import java.util.List;

public record RollingCreditLineBundleCategoryLengthRule(int maxLength) implements RollingCreditLineBundleRule {
    @Override
    public List<String> check(RollingCreditLineBundle item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
