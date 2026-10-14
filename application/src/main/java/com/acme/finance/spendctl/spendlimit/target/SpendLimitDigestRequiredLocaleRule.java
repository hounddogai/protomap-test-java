package com.acme.finance.spendctl.spendlimit.target;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitDigestRequiredLocaleRule(String message) implements SpendLimitDigestRule {
    @Override
    public List<String> check(SpendLimitDigest item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
