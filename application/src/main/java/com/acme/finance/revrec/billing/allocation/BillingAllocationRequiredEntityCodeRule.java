package com.acme.finance.revrec.billing.allocation;

import java.util.ArrayList;
import java.util.List;

public record BillingAllocationRequiredEntityCodeRule(String message) implements BillingAllocationRule {
    @Override
    public List<String> check(BillingAllocation item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
