package com.acme.finance.taxops.provision.preference;

import java.util.Map;

public record CategoryCappedProvisionWindowAdjuster(
        Map<String, Double> factors) implements CappedProvisionWindowAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(CappedProvisionWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
