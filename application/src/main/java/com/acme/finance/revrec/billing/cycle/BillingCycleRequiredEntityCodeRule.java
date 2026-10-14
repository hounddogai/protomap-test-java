package com.acme.finance.revrec.billing.cycle;

import java.util.ArrayList;
import java.util.List;

public record BillingCycleRequiredEntityCodeRule(String message) implements BillingCycleRule {
    @Override
    public List<String> check(BillingCycle item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
