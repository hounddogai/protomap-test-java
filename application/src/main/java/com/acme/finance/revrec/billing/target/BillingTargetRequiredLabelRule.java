package com.acme.finance.revrec.billing.target;

import java.util.ArrayList;
import java.util.List;

public record BillingTargetRequiredLabelRule(String message) implements BillingTargetRule {
    @Override
    public List<String> check(BillingTarget item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
