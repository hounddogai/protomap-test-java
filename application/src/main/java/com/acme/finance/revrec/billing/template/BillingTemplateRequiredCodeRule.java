package com.acme.finance.revrec.billing.template;

import java.util.ArrayList;
import java.util.List;

public record BillingTemplateRequiredCodeRule(String message) implements BillingTemplateRule {
    @Override
    public List<String> check(BillingTemplate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
