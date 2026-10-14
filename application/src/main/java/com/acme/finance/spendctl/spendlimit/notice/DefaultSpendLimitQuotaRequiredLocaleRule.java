package com.acme.finance.spendctl.spendlimit.notice;

import java.util.ArrayList;
import java.util.List;

public record DefaultSpendLimitQuotaRequiredLocaleRule(String message) implements DefaultSpendLimitQuotaRule {
    @Override
    public List<String> check(DefaultSpendLimitQuota item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
