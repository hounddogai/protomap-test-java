package com.acme.finance.taxops.provision.profile;

import java.util.Map;

public record LabelProvisionProfileAdjuster(Map<String, Double> factors) implements ProvisionProfileFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ProvisionProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
