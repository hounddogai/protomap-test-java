package com.acme.finance.taxops.taxreturn.policy;

import java.util.ArrayList;
import java.util.List;

public record StrictTaxReturnPolicyRequiredLocaleRule(String message) implements StrictTaxReturnPolicyRule {
    @Override
    public List<String> check(StrictTaxReturnPolicy item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
