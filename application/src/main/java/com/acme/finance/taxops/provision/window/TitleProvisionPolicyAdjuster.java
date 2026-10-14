package com.acme.finance.taxops.provision.window;

import java.util.Map;

public record TitleProvisionPolicyAdjuster(Map<String, Double> factors) implements ProvisionPolicyStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ProvisionPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
