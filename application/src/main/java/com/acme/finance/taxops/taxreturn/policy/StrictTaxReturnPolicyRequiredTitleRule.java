package com.acme.finance.taxops.taxreturn.policy;

import java.util.ArrayList;
import java.util.List;

public record StrictTaxReturnPolicyRequiredTitleRule(String message) implements StrictTaxReturnPolicyRule {
    @Override
    public List<String> check(StrictTaxReturnPolicy item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
