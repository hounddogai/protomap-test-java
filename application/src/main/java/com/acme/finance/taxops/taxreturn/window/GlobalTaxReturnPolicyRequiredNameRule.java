package com.acme.finance.taxops.taxreturn.window;

import java.util.ArrayList;
import java.util.List;

public record GlobalTaxReturnPolicyRequiredNameRule(String message) implements GlobalTaxReturnPolicyRule {
    @Override
    public List<String> check(GlobalTaxReturnPolicy item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
