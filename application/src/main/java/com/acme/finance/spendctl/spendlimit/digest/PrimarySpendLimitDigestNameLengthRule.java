package com.acme.finance.spendctl.spendlimit.digest;

import java.util.ArrayList;
import java.util.List;

public record PrimarySpendLimitDigestNameLengthRule(int maxLength) implements PrimarySpendLimitDigestRule {
    @Override
    public List<String> check(PrimarySpendLimitDigest item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
