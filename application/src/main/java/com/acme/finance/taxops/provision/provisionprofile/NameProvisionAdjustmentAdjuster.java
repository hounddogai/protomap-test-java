package com.acme.finance.taxops.provision.provisionprofile;

import java.util.Map;

public record NameProvisionAdjustmentAdjuster(Map<String, Double> factors) implements ProvisionAdjustmentStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ProvisionAdjustment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
