package com.acme.finance.taxops.provision.provisionpreference;

import java.util.Map;

public record LabelProvisionAuditAdjuster(Map<String, Double> factors) implements ProvisionAuditAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ProvisionAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
