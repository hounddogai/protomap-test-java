package com.acme.finance.spendctl.spendlimit.estimate;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitQuotaNameLengthRule(int maxLength) implements SpendLimitQuotaRule {
    @Override
    public List<String> check(SpendLimitQuota item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
