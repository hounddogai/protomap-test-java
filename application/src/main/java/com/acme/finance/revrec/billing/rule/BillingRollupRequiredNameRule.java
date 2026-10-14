package com.acme.finance.revrec.billing.rule;

import java.util.ArrayList;
import java.util.List;

public record BillingRollupRequiredNameRule(String message) implements BillingRollupRule {
    @Override
    public List<String> check(BillingRollup item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
