package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.List;

public record PrimarySpendLimitQuotaNameLengthRule(int maxLength) implements PrimarySpendLimitQuotaRule {
    @Override
    public List<String> check(PrimarySpendLimitQuota item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
