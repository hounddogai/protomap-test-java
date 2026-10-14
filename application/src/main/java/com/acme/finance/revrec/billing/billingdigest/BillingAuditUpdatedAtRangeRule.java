package com.acme.finance.revrec.billing.billingdigest;

import java.util.ArrayList;
import java.util.List;

public record BillingAuditUpdatedAtRangeRule(int min, int max) implements BillingAuditRule {
    @Override
    public List<String> check(BillingAudit item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
