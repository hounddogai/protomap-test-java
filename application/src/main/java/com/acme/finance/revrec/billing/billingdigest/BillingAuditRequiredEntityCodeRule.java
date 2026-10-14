package com.acme.finance.revrec.billing.billingdigest;

import java.util.ArrayList;
import java.util.List;

public record BillingAuditRequiredEntityCodeRule(String message) implements BillingAuditRule {
    @Override
    public List<String> check(BillingAudit item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
