package com.acme.finance.revrec.billing.window;

import java.util.ArrayList;
import java.util.List;

public record BillingWindowRequiredEntityCodeRule(String message) implements BillingWindowRule {
    @Override
    public List<String> check(BillingWindow item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
