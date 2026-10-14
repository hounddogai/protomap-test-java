package com.acme.finance.revrec.billing.rule;

import java.util.ArrayList;
import java.util.List;

public record BillingRollupRequiredCodeRule(String message) implements BillingRollupRule {
    @Override
    public List<String> check(BillingRollup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
