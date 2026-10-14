package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachDigestRequiredLocaleRule(String message) implements PolicyBreachDigestRule {
    @Override
    public List<String> check(PolicyBreachDigest item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
