package com.acme.finance.spendctl.spendlimit.estimate;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitQuotaRequiredNameRule(String message) implements SpendLimitQuotaRule {
    @Override
    public List<String> check(SpendLimitQuota item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
