package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.List;

public record PrimarySpendLimitQuotaRequiredOwnerIdRule(String message) implements PrimarySpendLimitQuotaRule {
    @Override
    public List<String> check(PrimarySpendLimitQuota item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
