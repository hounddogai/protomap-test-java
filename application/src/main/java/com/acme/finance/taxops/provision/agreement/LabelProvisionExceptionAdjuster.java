package com.acme.finance.taxops.provision.agreement;

import java.util.Map;

public record LabelProvisionExceptionAdjuster(Map<String, Double> factors) implements ProvisionExceptionAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ProvisionException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
