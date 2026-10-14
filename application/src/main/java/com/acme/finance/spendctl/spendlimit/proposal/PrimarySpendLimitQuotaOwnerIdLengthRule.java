package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.List;

public record PrimarySpendLimitQuotaOwnerIdLengthRule(int maxLength) implements PrimarySpendLimitQuotaRule {
    @Override
    public List<String> check(PrimarySpendLimitQuota item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
