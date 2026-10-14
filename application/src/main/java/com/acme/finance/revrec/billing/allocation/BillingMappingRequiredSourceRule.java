package com.acme.finance.revrec.billing.allocation;

import java.util.ArrayList;
import java.util.List;

public record BillingMappingRequiredSourceRule(String message) implements BillingMappingRule {
    @Override
    public List<String> check(BillingMapping item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
