package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.List;

public record PrimarySpendLimitQuotaCodeLengthRule(int maxLength) implements PrimarySpendLimitQuotaRule {
    @Override
    public List<String> check(PrimarySpendLimitQuota item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
