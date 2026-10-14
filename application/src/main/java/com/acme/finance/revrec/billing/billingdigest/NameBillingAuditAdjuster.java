package com.acme.finance.revrec.billing.billingdigest;

import java.util.Map;

public record NameBillingAuditAdjuster(Map<String, Double> factors) implements BillingAuditFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(BillingAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
