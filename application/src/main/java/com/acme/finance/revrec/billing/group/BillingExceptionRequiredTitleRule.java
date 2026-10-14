package com.acme.finance.revrec.billing.group;

import java.util.ArrayList;
import java.util.List;

public record BillingExceptionRequiredTitleRule(String message) implements BillingExceptionRule {
    @Override
    public List<String> check(BillingException item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
