package com.acme.finance.taxops.provision.schedule;

import java.util.Map;

public record LabelProvisionBundleAdjuster(Map<String, Double> factors) implements ProvisionBundleModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ProvisionBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
